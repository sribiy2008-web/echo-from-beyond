@echo off
where gradle >nul 2>nul
if %ERRORLEVEL% EQU 0 (
  gradle %*
  exit /b %ERRORLEVEL%
)
echo Gradle is not installed and the official wrapper JAR is not included in this generated ZIP.
echo Install Gradle or copy the official Forge MDK gradle wrapper, then run: gradlew.bat build
exit /b 1
