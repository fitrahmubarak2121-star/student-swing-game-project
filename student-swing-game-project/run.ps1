# PowerShell helper script to compile and run the Java Swing game project.
# This script will automatically check for the PostgreSQL JDBC connector, download it if missing,
# compile the Java source files, and run the application.

$ErrorActionPreference = "Stop"

# Ensure we are in the project root directory
$ProjectRoot = Split-Path -Parent -Path $MyInvocation.MyCommand.Definition
if ($ProjectRoot) {
    Set-Location $ProjectRoot
}

# Directories
$SrcDir = "src"
$BinDir = "bin"
$LibDir = "lib"
$DriverName = "postgresql-42.6.0.jar"
$DriverPath = Join-Path $LibDir $DriverName
$DriverUrl = "https://repo1.maven.org/maven2/org/postgresql/postgresql/42.6.0/postgresql-42.6.0.jar"

# 1. Create directory structures if they do not exist
if (-not (Test-Path $LibDir)) {
    Write-Host "Creating lib directory..." -ForegroundColor Cyan
    New-Item -ItemType Directory -Path $LibDir | Out-Null
}

if (-not (Test-Path $BinDir)) {
    Write-Host "Creating bin directory for class files..." -ForegroundColor Cyan
    New-Item -ItemType Directory -Path $BinDir | Out-Null
}

# 2. Check for PostgreSQL JDBC Driver
if (-not (Test-Path $DriverPath)) {
    Write-Host "PostgreSQL JDBC Driver not found in lib/." -ForegroundColor Yellow
    Write-Host "Downloading PostgreSQL Connector from Maven Central ($DriverUrl)..." -ForegroundColor Cyan
    try {
        [Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12
        Invoke-WebRequest -Uri $DriverUrl -OutFile $DriverPath -UseBasicParsing
        Write-Host "Download complete!" -ForegroundColor Green
    }
    catch {
        Write-Error "Failed to download JDBC driver automatically. Please download it manually and place it in the '$LibDir' directory."
        exit 1
    }
}

# 3. Clean up older compilation files inside bin
Write-Host "Cleaning up old build files..." -ForegroundColor Cyan
Get-ChildItem -Path $BinDir -Include *.class -Recurse | Remove-Item -Force

# 4. Compile the Java files
Write-Host "Compiling Java source files..." -ForegroundColor Cyan
$JavaFiles = Get-ChildItem -Path $SrcDir -Filter *.java | ForEach-Object { $_.FullName }

if ($JavaFiles.Count -eq 0) {
    Write-Error "No Java source files found in src/."
    exit 1
}

# Classpath: current bin directory and all JARs inside lib
$ClassPath = "$BinDir;lib/*"

# Call javac
& javac -d $BinDir -cp $ClassPath $JavaFiles

if ($LASTEXITCODE -eq 0) {
    Write-Host "Compilation successful!" -ForegroundColor Green
} else {
    Write-Error "Compilation failed. Check errors above."
    exit 1
}

# 5. Run the application
Write-Host "Launching Tic-Tac-Toe Game application..." -ForegroundColor Green
& java -cp $ClassPath Main
