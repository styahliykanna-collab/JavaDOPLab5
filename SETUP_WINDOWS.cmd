@echo off
setlocal
echo Ensure java -version shows JDK 25 and gradle --version works.
java -version
gradle wrapper --gradle-version 9.9.2
if errorlevel 1 exit /b 1
call gradlew.bat clean test
if errorlevel 1 exit /b 1
echo Tests completed successfully.
