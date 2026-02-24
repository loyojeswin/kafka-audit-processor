@echo off
REM Build All Services Script for Kafka Audit Processor (Windows)
REM This script builds all audit processor services and clients

echo 🏗️  Building all Kafka audit processor services...

REM Check if Maven is installed
mvn --version >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERROR] Maven is not installed or not in PATH
    exit /b 1
)

REM Check if Java is installed
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERROR] Java is not installed or not in PATH
    exit /b 1
)

REM Get script directory
set SCRIPT_DIR=%~dp0
set PROJECT_ROOT=%SCRIPT_DIR%..

echo [INFO] Project root: %PROJECT_ROOT%

REM Array of services and clients to build
set "services=services\branch-audit-processor"
set "clients=clients\test-data-producer"

REM Build services
for %%s in (%services%) do (
    set service_path=%PROJECT_ROOT%\%%s
    
    if not exist "!service_path!" (
        echo [WARN] Service directory not found: !service_path!
        goto :next_service
    )
    
    echo [INFO] Building service: %%s
    
    cd "!service_path!"
    
    REM Clean and compile
    mvn clean compile
    if !errorlevel! neq 0 (
        echo [ERROR] Failed to compile %%s
        exit /b 1
    )
    echo [INFO] ✅ Successfully compiled %%s
    
    REM Run tests
    mvn test
    if !errorlevel! neq 0 (
        echo [WARN] ⚠️  Tests failed for %%s (continuing build)
    ) else (
        echo [INFO] ✅ Tests passed for %%s
    )
    
    REM Package
    mvn package -DskipTests
    if !errorlevel! neq 0 (
        echo [ERROR] Failed to package %%s
        exit /b 1
    )
    echo [INFO] ✅ Successfully packaged %%s
    
    :next_service
)

REM Build clients
for %%c in (%clients%) do (
    set client_path=%PROJECT_ROOT%\%%c
    
    if not exist "!client_path!" (
        echo [WARN] Client directory not found: !client_path!
        goto :next_client
    )
    
    echo [INFO] Building client: %%c
    
    cd "!client_path!"
    
    REM Clean and compile
    mvn clean compile
    if !errorlevel! neq 0 (
        echo [ERROR] Failed to compile %%c
        exit /b 1
    )
    echo [INFO] ✅ Successfully compiled %%c
    
    REM Run tests
    mvn test
    if !errorlevel! neq 0 (
        echo [WARN] ⚠️  Tests failed for %%c (continuing build)
    ) else (
        echo [INFO] ✅ Tests passed for %%c
    )
    
    REM Package
    mvn package -DskipTests
    if !errorlevel! neq 0 (
        echo [ERROR] Failed to package %%c
        exit /b 1
    )
    echo [INFO] ✅ Successfully packaged %%c
    
    :next_client
)

echo [INFO] 🎉 All audit processor services and clients built successfully!

REM Return to project root
cd "%PROJECT_ROOT%"

echo [INFO] Build artifacts location:
for %%s in (%services% %clients%) do (
    set component_path=%PROJECT_ROOT%\%%s
    if exist "!component_path!" (
        for /f "delims=" %%f in ('dir "!component_path!\target\*.jar" /b /a-d 2^>nul ^| findstr /v sources') do (
            echo   - %%s: !component_path!\target\%%f
            goto :found_jar
        )
        :found_jar
    )
)

echo [INFO] 🚀 To run services:
echo   Services: scripts\run-services.bat
echo   Clients: scripts\run-clients.bat
echo   All: docker-compose up -d

pause
