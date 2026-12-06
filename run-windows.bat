@echo off
cd /d "%~dp0"
echo Starting StudentHub with the default H2 database...
mvn spring-boot:run
pause
