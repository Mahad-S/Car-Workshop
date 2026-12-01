@echo off
title Car Workshop
cd /d "%~dp0"

echo Starting Car Workshop...

where java >nul 2>&1
if errorlevel 1 (
    pause
    exit /b 1
)

call mvnw.cmd spring-boot:run

pause