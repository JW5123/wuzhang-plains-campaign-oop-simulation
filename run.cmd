@echo off
setlocal
pushd "%~dp0"
set "JDK=C:\Java\jdk-21.0.3+9\bin"
if not exist "%JDK%\javac.exe" set "JDK=%JAVA_HOME%\bin"
if not exist "%JDK%\javac.exe" (
    echo JDK 21 required. Set JAVA_HOME.
    exit /b 1
)
for /f "tokens=2 delims=:" %%i in ('chcp') do set "OLDCP=%%i"
chcp 65001 >nul
"%JDK%\javac.exe" --release 21 -encoding UTF-8 -d out diagram\*.java story\*.java ^
    story\character\*.java story\army\*.java story\campaign\*.java ^
    story\order\*.java story\strategy\*.java
if errorlevel 1 goto failed
if /i "%~1"=="build" goto done
"%JDK%\java.exe" -Dstdout.encoding=UTF-8 -cp out story.Main
if errorlevel 1 goto failed
if "%~1"=="" pause
:done
chcp %OLDCP% >nul
popd
exit /b 0
:failed
chcp %OLDCP% >nul
popd
pause
exit /b 1
