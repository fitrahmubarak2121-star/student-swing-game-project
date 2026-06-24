@echo off
setlocal enabledelayedexpansion

:: Check for Java
where java >nul 2>nul
if !errorlevel! neq 0 (
    echo [ERROR] Java runtime (java) is not installed or not in PATH.
    pause
    exit /b 1
)

where javac >nul 2>nul
if !errorlevel! neq 0 (
    echo [ERROR] Java compiler (javac) is not installed or not in PATH.
    pause
    exit /b 1
)

:: Create directories
if not exist lib mkdir lib
if not exist bin mkdir bin

:: Check for Driver (PostgreSQL)
if not exist "lib\postgresql-42.6.0.jar" (
    echo [INFO] PostgreSQL JDBC driver is missing. Downloading postgresql-42.6.0.jar...
    powershell -Command "[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12; Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/org/postgresql/postgresql/42.6.0/postgresql-42.6.0.jar' -OutFile 'lib\postgresql-42.6.0.jar' -UseBasicParsing"
    if !errorlevel! neq 0 (
        echo [ERROR] Failed to download JDBC driver automatically.
        echo Please download it manually and save it to the "lib" folder.
        pause
        exit /b 1
    )
    echo [INFO] Download complete!
)

:: Clean bin
echo [INFO] Cleaning build directory...
del /f /q bin\*.class 2>nul

:: Compile
echo [INFO] Compiling Java source files...
javac -d bin -cp "bin;lib/*" src\*.java
if !errorlevel! neq 0 (
    echo [ERROR] Compilation failed. Please check compiler output.
    pause
    exit /b 1
)
echo [INFO] Compilation successful!

:: Run
echo [INFO] Launching game application...
java -cp "bin;lib/*" Main
if !errorlevel! neq 0 (
    echo [INFO] Application exited with code !errorlevel!.
)
pause
