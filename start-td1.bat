@echo off
echo ================================
echo    TD1 Server Management System
echo    Quick Start Installation
echo ================================
echo.

echo Checking Java installation...
java --version
if errorlevel 1 (
    echo ERROR: Java not found! Please install Java 21 first.
    pause
    exit /b 1
)

echo.
echo Java is installed! Checking Maven...
mvn --version
if errorlevel 1 (
    echo.
    echo WARNING: Maven not found!
    echo.
    echo To run the application, you need Maven. Please install Maven:
    echo 1. Download from: https://maven.apache.org/download.cgi
    echo 2. Extract to: C:\Program Files\Apache\maven
    echo 3. Add to PATH: C:\Program Files\Apache\maven\bin
    echo 4. Open new command prompt and try again
    echo.
    echo Alternative: Use the JAR file if it's already built:
    echo   java -jar target\TD1-0.0.1-SNAPSHOT.jar --spring.profiles.active=h2
    echo.
    pause
    exit /b 1
)

echo.
echo Maven found! Running the application...
echo Starting TD1 Server on port 8081...
echo Access at: http://localhost:8081/swagger-ui.html
echo.
echo Press Ctrl+C to stop the server.
echo.

mvn spring-boot:run

pause