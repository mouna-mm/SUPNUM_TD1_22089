@echo off
echo ================================
echo    Maven Quick Installation
echo ================================
echo.

echo Downloading Maven...
echo.

REM Download Maven 3.9.4 (latest stable)
powershell -Command "Invoke-WebRequest -Uri 'https://archive.apache.org/dist/maven/maven-3/3.9.4/binaries/apache-maven-3.9.4-bin.zip' -OutFile 'maven.zip'"

if not exist maven.zip (
    echo ERROR: Failed to download Maven
    pause
    exit /b 1
)

echo.
echo Extracting Maven...
powershell -Command "Expand-Archive -Path 'maven.zip' -DestinationPath 'C:\Program Files\' -Force"

REM Set environment variables
set MAVEN_HOME=C:\Program Files\apache-maven-3.9.4
set PATH=%MAVEN_HOME%\bin;%PATH%

echo.
echo Maven installed to: %MAVEN_HOME%
echo.
echo Adding to PATH environment variable...
echo Please add this to your system PATH: %MAVEN_HOME%\bin
echo.

echo Testing Maven installation...
mvn --version

if errorlevel 1 (
    echo.
    echo Maven installation failed or PATH not set correctly.
    echo Please manually add %MAVEN_HOME%\bin to your PATH.
    echo.
    pause
    exit /b 1
)

echo.
echo SUCCESS! Maven is now installed.
echo Now you can run the TD1 application with:
echo   cd c:/Users/lapto/Downloads/TD1
echo   start-td1.bat
echo.

pause