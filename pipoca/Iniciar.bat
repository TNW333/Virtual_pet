@echo off
setlocal
chcp 65001 >nul
cd /d "%~dp0"
set "PET_BIN="
where javac >nul 2>nul
if not errorlevel 1 goto iniciar
if defined JAVA_HOME if exist "%JAVA_HOME%\bin\java.exe" set "PET_BIN=%JAVA_HOME%\bin\"
if not defined PET_BIN for /d %%J in ("%USERPROFILE%\.jdks\*") do if exist "%%~fJ\bin\javac.exe" set "PET_BIN=%%~fJ\bin\"
:iniciar
if not exist "%TEMP%\pipoca-terminal-classes" mkdir "%TEMP%\pipoca-terminal-classes"
"%PET_BIN%javac" -encoding UTF-8 -d "%TEMP%\pipoca-terminal-classes" Pet.java Simulador.java
if errorlevel 1 (
  pause
  exit /b 1
)
"%PET_BIN%java" -cp "%TEMP%\pipoca-terminal-classes" Simulador
pause

