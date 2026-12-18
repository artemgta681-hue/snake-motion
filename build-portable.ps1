param(
    [string]$JdkHome = $env:JAVA_HOME,
    [string]$OutputDirectory = (Join-Path $PSScriptRoot 'dist')
)

$ErrorActionPreference = 'Stop'
if (!$JdkHome) {
    $javac = Get-Command javac.exe -ErrorAction Stop
    $JdkHome = Split-Path (Split-Path $javac.Source -Parent) -Parent
}

$OutputDirectory = [IO.Path]::GetFullPath($OutputDirectory)
[void][IO.Directory]::CreateDirectory($OutputDirectory)
$buildDirectory = Join-Path $OutputDirectory ('build-' + [Guid]::NewGuid().ToString('N'))
$payload = Join-Path $buildDirectory 'payload'
[void][IO.Directory]::CreateDirectory($payload)
$classes = Join-Path $buildDirectory 'classes'
[void][IO.Directory]::CreateDirectory($classes)

try {
    & (Join-Path $JdkHome 'bin/javac.exe') -encoding UTF-8 --release 8 -d $classes (Join-Path $PSScriptRoot 'SnakeMotion.java')
    if ($LASTEXITCODE -ne 0) { throw 'Java compilation failed.' }

    $jar = Join-Path $payload 'SnakeMotion.jar'
    & (Join-Path $JdkHome 'bin/jar.exe') cfe $jar SnakeMotion -C $classes .
    if ($LASTEXITCODE -ne 0) { throw 'JAR creation failed.' }

    & (Join-Path $JdkHome 'bin/jlink.exe') --add-modules java.desktop --strip-debug --no-header-files --no-man-pages --compress=2 --output (Join-Path $payload 'runtime')
    if ($LASTEXITCODE -ne 0) { throw 'Bundled Java runtime creation failed.' }

    Add-Type -AssemblyName System.IO.Compression.FileSystem
    $archive = Join-Path $buildDirectory 'payload.zip'
    [IO.Compression.ZipFile]::CreateFromDirectory($payload, $archive, [IO.Compression.CompressionLevel]::Optimal, $false)

    $compiler = Join-Path $env:WINDIR 'Microsoft.NET/Framework64/v4.0.30319/csc.exe'
    $exe = Join-Path $OutputDirectory 'SnakeMotion.exe'
    & $compiler /nologo /target:winexe /platform:x64 /optimize+ '/reference:System.IO.Compression.FileSystem.dll' '/reference:System.Windows.Forms.dll' "/resource:$archive,SnakeMotion.Payload.zip" "/out:$exe" (Join-Path $PSScriptRoot 'PortableLauncher.cs')
    if ($LASTEXITCODE -ne 0) { throw 'Portable launcher compilation failed.' }

    Copy-Item -LiteralPath $jar -Destination (Join-Path $OutputDirectory 'SnakeMotion.jar') -Force
    Write-Output "Created $exe"
}
finally {
    # The generated build directory is a unique child of the chosen output directory.
    $resolvedBuild = [IO.Path]::GetFullPath($buildDirectory)
    $prefix = $OutputDirectory.TrimEnd([IO.Path]::DirectorySeparatorChar, [IO.Path]::AltDirectorySeparatorChar) + [IO.Path]::DirectorySeparatorChar
    if ($resolvedBuild.StartsWith($prefix, [StringComparison]::OrdinalIgnoreCase) -and (Test-Path -LiteralPath $resolvedBuild)) {
        Remove-Item -LiteralPath $resolvedBuild -Recurse -Force
    }
}
