using System;
using System.Diagnostics;
using System.IO;
using System.IO.Compression;
using System.Reflection;
using System.Windows.Forms;

internal static class PortableLauncher
{
    [STAThread]
    private static void Main()
    {
        string directory = Path.Combine(Path.GetTempPath(), "SnakeMotion-" + Guid.NewGuid().ToString("N"));

        try
        {
            Directory.CreateDirectory(directory);
            string archive = Path.Combine(directory, "payload.zip");

            using (Stream source = Assembly.GetExecutingAssembly()
                .GetManifestResourceStream("SnakeMotion.Payload.zip"))
            {
                if (source == null)
                    throw new InvalidOperationException("The application payload is missing.");

                using (FileStream destination = File.Create(archive))
                    source.CopyTo(destination);
            }

            ZipFile.ExtractToDirectory(archive, directory);
            File.Delete(archive);

            var start = new ProcessStartInfo
            {
                FileName = Path.Combine(directory, "runtime", "bin", "javaw.exe"),
                Arguments = "-jar SnakeMotion.jar",
                WorkingDirectory = directory,
                UseShellExecute = false,
                CreateNoWindow = true
            };

            using (Process java = Process.Start(start))
            {
                if (java == null)
                    throw new InvalidOperationException("Java could not be started.");

                java.WaitForExit();
                if (java.ExitCode != 0)
                    throw new InvalidOperationException("Java exited with code " + java.ExitCode + ".");
            }
        }
        catch (Exception error)
        {
            MessageBox.Show(error.Message, "SnakeMotion", MessageBoxButtons.OK, MessageBoxIcon.Error);
        }
        finally
        {
            try
            {
                // This unique directory contains only the files extracted by this instance.
                if (Directory.Exists(directory))
                    Directory.Delete(directory, true);
            }
            catch (IOException) { }
            catch (UnauthorizedAccessException) { }
        }
    }
}
