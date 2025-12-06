@echo off
REM E-Learning Platform - Build and Run Script

echo ╔═════════════════════════════════════════════╗
echo ║   E-Learning Platform - Java Application   ║
echo ╚═════════════════════════════════════════════╝
echo.

REM Create output directory
if not exist "out" mkdir out

echo Compiling Java files...
javac -d out src/models/*.java src/services/*.java src/utils/*.java src/ui/*.java ELearningApp.java

if errorlevel 1 (
    echo.
    echo ✗ Compilation failed!
    pause
    exit /b 1
)

echo ✓ Compilation successful!
echo.
echo Running E-Learning Application...
echo.

java -cp out ELearningApp

pause
