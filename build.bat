@echo off
REM Build script untuk SIAcademic di Windows

echo ===============================================
echo SIAcademic - Build Script
echo ===============================================

REM Create bin directory
if not exist bin mkdir bin

echo Compiling Java source files...
javac -d bin -sourcepath src/main/java -cp "lib/*" src/main/java/com/siakademik/config/*.java src/main/java/com/siakademik/model/*.java src/main/java/com/siakademik/enums/*.java src/main/java/com/siakademik/utils/*.java src/main/java/com/siakademik/dao/*.java src/main/java/com/siakademik/service/*.java src/main/java/com/siakademik/controller/*.java src/main/java/com/siakademik/view/*.java src/main/java/com/siakademik/view/admin/*.java src/main/java/com/siakademik/view/operator/*.java src/main/java/com/siakademik/view/shared/*.java src/main/java/com/siakademik/main/*.java

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ✓ Compilation successful!
    echo.
    echo To run the application, use:
    echo java -cp bin;lib/* com.siakademik.main.Main
) else (
    echo.
    echo ✗ Compilation failed!
    exit /b 1
)

pause

