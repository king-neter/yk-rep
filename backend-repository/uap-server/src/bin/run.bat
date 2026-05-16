@echo off
setlocal

set "BIN_DIR=%~dp0"
set "BASE_DIR=%BIN_DIR%.."
set "APP_JAR=%BASE_DIR%\@project.build.finalName@.war"
set "CONFIG_DIR=%BASE_DIR%\config\"
set "LOG_DIR=%BASE_DIR%\logs"

if not exist "%LOG_DIR%" mkdir "%LOG_DIR%"

java -Duap.logging.path="%LOG_DIR%" -jar "%APP_JAR%" ^
  --spring.config.location="file:%CONFIG_DIR%" ^
  --logging.config="file:%CONFIG_DIR%log4j2.xml"

endlocal
