@echo off
echo Cleaning...
if exist build rmdir /s /q build
mkdir build

echo Compiling...
dir /s /B src\*.java > sources.txt
javac -cp "lib\*" -d build @sources.txt
if %errorlevel% neq 0 (
    echo Compilation Failed!
    pause
    exit /b %errorlevel%
)

echo Running SAP ERP...
java -cp "build;lib\*" com.saperp.Main
pause
