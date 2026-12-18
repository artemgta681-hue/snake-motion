@echo off
setlocal
cd /d "%~dp0"
where java >nul 2>nul
if errorlevel 1 (
    echo Java was not found. Install JDK 17 or newer and enable PATH.
    pause
    exit /b 1
)
where javac >nul 2>nul
if errorlevel 1 (
    echo Java compiler was not found. Install JDK 17 or newer and enable PATH.
    pause
    exit /b 1
)
javac -encoding UTF-8 SnakeMotion.java
if errorlevel 1 (
    pause
    exit /b 1
)
java SnakeMotion
if errorlevel 1 pause
