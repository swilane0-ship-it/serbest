#!/bin/bash

echo "========================================"
echo "  Система аренды транспортных средств"
echo "========================================"
echo ""

echo "[1/4] Проверка Java..."
if ! command -v java &> /dev/null; then
    echo "ОШИБКА: Java не установлена или не найдена в PATH"
    echo "Установите Java 17 или выше"
    exit 1
fi
java -version
echo "Java найдена!"
echo ""

echo "[2/4] Проверка Maven..."
if ! command -v mvn &> /dev/null; then
    echo "ОШИБКА: Maven не установлен или не найден в PATH"
    echo "Установите Maven"
    exit 1
fi
mvn -version
echo "Maven найден!"
echo ""

echo "[3/4] Переход в папку проекта..."
cd "$(dirname "$0")"
echo "Текущая папка: $(pwd)"
echo ""

echo "[4/4] Запуск приложения..."
echo ""
echo "========================================"
echo "  Приложение запускается..."
echo "  После запуска откройте в браузере:"
echo "  http://localhost:8080"
echo "========================================"
echo ""
echo "Для остановки нажмите Ctrl+C"
echo ""

mvn spring-boot:run

