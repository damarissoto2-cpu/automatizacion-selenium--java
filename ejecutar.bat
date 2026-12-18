@echo off
REM Ejecuta todas las pruebas de automatización.
REM Requisitos: Java 17 o superior, Maven y Google Chrome instalados.
REM Uso: doble clic en este archivo.

echo Ejecutando pruebas...
echo.
call mvn test
echo.
if %ERRORLEVEL% EQU 0 (
    echo RESULTADO: todas las pruebas pasaron.
) else (
    echo RESULTADO: hay pruebas que fallaron. Revisa el mensaje anterior.
)
echo.
pause
