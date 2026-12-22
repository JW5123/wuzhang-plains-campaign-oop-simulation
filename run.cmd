@echo off
setlocal
pushd "%~dp0"
for /f "tokens=2 delims=:" %%i in ('chcp') do set "OLDCP=%%i"
chcp 65001 >nul
if exist "story.jar" goto portable
if exist "runtime\bin\java.exe" goto portable
set "JDK=C:\Java\jdk-21.0.3+9\bin"
if not exist "%JDK%\javac.exe" set "JDK=%JAVA_HOME%\bin"
if not exist "%JDK%\javac.exe" (
    echo For development set JAVA_HOME to JDK 21. For portable use extract the full Windows ZIP.
    goto failed
)
"%JDK%\javac.exe" --release 21 -encoding UTF-8 -d out diagram\*.java story\*.java ^
    story\character\*.java story\army\*.java story\campaign\*.java ^
    story\order\*.java story\strategy\*.java
if errorlevel 1 goto failed
if /i "%~1"=="build" goto done
"%JDK%\java.exe" -Dstdout.encoding=UTF-8 -cp out story.Main
goto result
:portable
"runtime\bin\java.exe" -Dstdout.encoding=UTF-8 -jar story.jar
:result
if errorlevel 1 goto failed
if "%~1"=="" pause
:done
chcp %OLDCP% >nul
popd
exit /b 0
:failed
chcp %OLDCP% >nul
popd
if "%~1"=="" pause
exit /b 1
