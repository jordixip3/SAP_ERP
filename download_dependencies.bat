@echo off
echo ========================================
echo SAP ERP - Dependency Downloader
echo ========================================
echo.

if not exist lib mkdir lib

echo Downloading SQLite JDBC Driver...
powershell -Command "& {Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.44.1.0/sqlite-jdbc-3.44.1.0.jar' -OutFile 'lib\sqlite-jdbc-3.44.1.0.jar'}"

echo Downloading SLF4J API...
powershell -Command "& {Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/org/slf4j/slf4j-api/2.0.9/slf4j-api-2.0.9.jar' -OutFile 'lib\slf4j-api-2.0.9.jar'}"

echo Downloading SLF4J Simple...
powershell -Command "& {Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/org/slf4j/slf4j-simple/2.0.9/slf4j-simple-2.0.9.jar' -OutFile 'lib\slf4j-simple-2.0.9.jar'}"

echo Downloading Apache PDFBox...
powershell -Command "& {Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/org/apache/pdfbox/pdfbox/2.0.30/pdfbox-2.0.30.jar' -OutFile 'lib\pdfbox-2.0.30.jar'}"

echo Downloading FontBox...
powershell -Command "& {Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/org/apache/pdfbox/fontbox/2.0.30/fontbox-2.0.30.jar' -OutFile 'lib\fontbox-2.0.30.jar'}"

echo Downloading Commons Logging...
powershell -Command "& {Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/commons-logging/commons-logging/1.2/commons-logging-1.2.jar' -OutFile 'lib\commons-logging-1.2.jar'}"

if %errorlevel% equ 0 (
    echo.
    echo ========================================
    echo Dependencies downloaded successfully!
    echo ========================================
) else (
    echo.
    echo ========================================
    echo ERROR: Failed to download dependencies
    echo ========================================
)

pause
