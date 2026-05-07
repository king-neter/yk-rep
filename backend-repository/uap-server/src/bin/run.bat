@echo off
setlocal

set "BIN_DIR=%~dp0"
set "BASE_DIR=%BIN_DIR%.."
set "APP_JAR=%BASE_DIR%\@project.build.finalName@.jar"
set "CONFIG_DIR=%BASE_DIR%\config\"

java -jar "%APP_JAR%" --spring.config.location="%CONFIG_DIR%"

endlocal
