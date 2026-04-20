@echo off
REM Run script untuk SIAcademic di Windows

echo ===============================================
echo SIAcademic - Application Launcher
echo ===============================================

if not exist bin (
    echo.
    echo ✗ bin folder not found!
    echo Please run build.bat first to compile the project.
    pause
    exit /b 1
)

echo.
echo Starting SIAcademic Application...
echo.

java -cp bin;lib/* com.siakademik.main.Main

pause

