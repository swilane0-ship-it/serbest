# Система аренды транспортных средств

Веб-приложение на Spring Boot с демонстрацией всех концепций ООП в Java.

## Демонстрируемые концепции

1. **Inheritance (Наследование)** - Car, Motorcycle, Truck наследуются от Vehicle
2. **Abstract Class (Абстрактный класс)** - Vehicle является абстрактным классом
3. **Interface (Интерфейс)** - Rentable определяет контракт для аренды
4. **Polymorphism (Полиморфизм)** - работа с объектами через базовые типы
5. **Exception Handling (Обработка исключений)** - кастомные исключения и их обработка

## Требования

- Java 17 или выше
- Maven 3.6+

## Запуск приложения

### Способ 1: Через Maven

```bash
mvn spring-boot:run
```

### Способ 2: Сборка и запуск JAR

```bash
mvn clean package
java -jar target/vehicle-rental-system-1.0.0.jar
```

## Доступ к приложению

После запуска откройте в браузере:
```
http://localhost:8080
```

## Функционал

- Просмотр всех транспортных средств
- Фильтрация по типу транспорта
- Аренда транспортных средств
- Возврат арендованного транспорта
- Статистика в реальном времени
- Красивый современный интерфейс

## Структура проекта

```
src/
├── main/
│   ├── java/com/rental/
│   │   ├── model/          # Модели (Vehicle, Car, Motorcycle, Truck)
│   │   ├── exception/      # Исключения
│   │   ├── dto/            # Data Transfer Objects
│   │   ├── service/        # Бизнес-логика
│   │   ├── controller/     # REST контроллеры
│   │   └── RentalApplication.java
│   └── resources/
│       ├── templates/      # HTML шаблоны
│       ├── static/        # CSS, JS
│       └── application.properties
└── pom.xml
```

## Технологии

- Spring Boot 3.2.0
- Thymeleaf (шаблонизатор)
- Vanilla JavaScript
- CSS3 (современный дизайн)

## Публикация на GitHub

### Шаг 1: Создание репозитория на GitHub

1. Перейдите на [GitHub.com](https://github.com) и войдите в свой аккаунт
2. Нажмите кнопку **"+"** в правом верхнем углу и выберите **"New repository"**
3. Заполните форму:
   - **Repository name**: `vehicle-rental-system` (или любое другое имя)
   - **Description**: "Система аренды транспортных средств на Spring Boot"
   - Выберите **Public** или **Private**
   - **НЕ** добавляйте README, .gitignore или лицензию (они уже есть в проекте)
4. Нажмите **"Create repository"**

### Шаг 2: Инициализация Git в проекте

Откройте терминал (PowerShell или Command Prompt) в папке проекта и выполните:

```bash
# Инициализация Git репозитория
git init

# Добавление всех файлов
git add .

# Первый коммит
git commit -m "Initial commit: Vehicle Rental System"
```

### Шаг 3: Подключение к GitHub и отправка

```bash
# Добавление удаленного репозитория (замените YOUR_USERNAME на ваш GitHub username)
git remote add origin https://github.com/YOUR_USERNAME/vehicle-rental-system.git

# Отправка кода на GitHub
git branch -M main
git push -u origin main
```

**Примечание**: Если вы используете GitHub с двухфакторной аутентификацией, вам может понадобиться:
- Личный токен доступа (Personal Access Token) вместо пароля
- Или настроить SSH ключи

### Альтернативный способ через GitHub Desktop

1. Скачайте и установите [GitHub Desktop](https://desktop.github.com/)
2. Откройте GitHub Desktop
3. File → Add Local Repository → выберите папку проекта
4. Нажмите **"Publish repository"** в правом верхнем углу
5. Введите имя репозитория и нажмите **"Publish"**

### Что будет загружено на GitHub

Благодаря файлу `.gitignore`, на GitHub **НЕ** будут загружены:
- Скомпилированные файлы (`.class`)
- Папка `target/` (Maven сборки)
- Файлы IDE (`.idea/`, `.vscode/`)
- Временные файлы

Будут загружены только исходные коды и конфигурационные файлы проекта.
