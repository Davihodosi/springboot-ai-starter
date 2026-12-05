@echo off
setlocal
set ROOT_DIR=%~dp0
set WRAPPER_DIR=%ROOT_DIR%\.mvn\wrapper
set WRAPPER_JAR=%WRAPPER_DIR%\maven-wrapper.jar
set PROPERTIES=%WRAPPER_DIR%\maven-wrapper.properties
if not exist "%WRAPPER_JAR%" (
  powershell -NoProfile -ExecutionPolicy Bypass -Command "$line = Get-Content '%PROPERTIES%' | Where-Object { $_ -like 'wrapperUrl=*' } | Select-Object -First 1; if (-not $line) { throw 'wrapperUrl missing' }; $url = $line.Substring(11); Invoke-WebRequest -Uri $url -OutFile '%WRAPPER_JAR%'"
  if errorlevel 1 exit /b 1
)
java -Dmaven.multiModuleProjectDirectory="%ROOT_DIR%" -classpath "%WRAPPER_JAR%" org.apache.maven.wrapper.MavenWrapperMain %*
exit /b %ERRORLEVEL%
