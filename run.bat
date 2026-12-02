@echo off
if not exist out mkdir out
dir /s /b src\vault\*.java > sources.tmp
javac -d out @sources.tmp
if errorlevel 1 ( del sources.tmp & echo Erro na compilacao & exit /b 1 )
del sources.tmp
java -cp out vault.Main %*