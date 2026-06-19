@echo off
chcp 65001 > nul

echo ===================================================
echo   Compilando o Sistema de Clinica Veterinaria...
echo ===================================================
if not exist bin mkdir bin

javac -encoding UTF-8 -d bin src/clinica/*.java

if %errorlevel% neq 0 (
    echo [ERRO] Ocorreu um erro durante a compilacao.
    pause
    exit /b %errorlevel%
)

echo [SUCESSO] Compilacao concluida!
echo.
echo ===================================================
echo   Iniciando o Sistema...
echo ===================================================
echo.

java -Dfile.encoding=UTF-8 -cp bin clinica.Main

pause
