@echo off
echo ========================================
echo   Система аренды транспортных средств
echo ========================================
echo.

echo [1/4] Проверка Java...
java -version
if %errorlevel% neq 0 (
    echo ОШИБКА: Java не установлена или не найдена в PATH
    echo Установите Java 17 или выше с https://adoptium.net/
    pause
    exit /b 1
)
echo Java найдена!
echo.

echo [2/4] Проверка Maven...
mvn -version
if %errorlevel% neq 0 (
    echo ОШИБКА: Maven не установлен или не найден в PATH
    echo Установите Maven с https://maven.apache.org/download.cgi
    pause
    exit /b 1
)
echo Maven найден!
echo.

echo [3/4] Переход в папку проекта...
cd /d "%~dp0"
echo Текущая папка: %CD%
echo.

echo [4/4] Запуск приложения...
echo.
echo ========================================
echo   Приложение запускается...
echo   После запуска откройте в браузере:
echo   http://localhost:8080
echo ========================================
echo.
echo Для остановки нажмите Ctrl+C
echo.

mvn spring-boot:run

pause

