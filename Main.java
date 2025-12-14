/**
 * Главный класс Main - демонстрирует все концепции ООП в действии
 * 
 * Демонстрируемые концепции:
 * 1. Inheritance (Наследование) - Car, Motorcycle, Truck наследуются от Vehicle
 * 2. Abstract Class (Абстрактный класс) - Vehicle является абстрактным
 * 3. Interface (Интерфейс) - Rentable определяет контракт для аренды
 * 4. Polymorphism (Полиморфизм) - работа с объектами через базовые типы
 * 5. Exception Handling (Обработка исключений) - кастомные исключения и их обработка
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Система аренды транспортных средств ===\n");
        
        // Создаем систему аренды
        RentalSystem rentalSystem = new RentalSystem();
        
        // Создаем различные транспортные средства
        // Демонстрация Inheritance - создаем объекты наследников
        Car car1 = new Car("Toyota", "Camry", 2022, 3000, 5, "Бензин");
        Car car2 = new Car("Tesla", "Model 3", 2023, 5000, 5, "Электричество");
        Motorcycle bike1 = new Motorcycle("Yamaha", "YZF-R1", 2023, 2000, 998, false);
        Motorcycle bike2 = new Motorcycle("Ural", "Gear Up", 2022, 2500, 749, true);
        Truck truck1 = new Truck("Mercedes", "Actros", 2021, 8000, 20.0, 3);
        Truck truck2 = new Truck("Volvo", "FH16", 2023, 10000, 25.0, 4);
        
        // Добавляем транспорт в систему
        // Демонстрация Polymorphism - передаем разные типы как Vehicle
        System.out.println("--- Добавление транспорта ---");
        rentalSystem.addVehicle(car1);
        rentalSystem.addVehicle(car2);
        rentalSystem.addVehicle(bike1);
        rentalSystem.addVehicle(bike2);
        rentalSystem.addVehicle(truck1);
        rentalSystem.addVehicle(truck2);
        
        // Показываем все транспортные средства
        rentalSystem.showAllVehicles();
        
        // Демонстрация Polymorphism и Interface
        // Работаем с объектами через интерфейс Rentable
        System.out.println("\n--- Аренда транспорта ---");
        
        // Успешная аренда
        rentalSystem.rentVehicle(car1, 5);
        rentalSystem.rentVehicle(bike1, 3);
        rentalSystem.rentVehicle(truck1, 10);
        
        // Демонстрация Exception Handling - попытка арендовать уже арендованный транспорт
        System.out.println("\n--- Попытка повторной аренды (демонстрация исключений) ---");
        rentalSystem.rentVehicle(car1, 2); // Ошибка - уже арендован
        
        // Демонстрация Exception Handling - невалидный период аренды
        System.out.println("\n--- Попытка аренды с невалидным периодом ---");
        rentalSystem.rentVehicle(car2, -5); // Ошибка - отрицательное число
        rentalSystem.rentVehicle(car2, 500); // Ошибка - слишком много дней
        
        // Показываем доступные транспортные средства
        rentalSystem.showAvailableVehicles();
        
        // Демонстрация Polymorphism - работа с коллекцией через базовый тип
        System.out.println("\n--- Поиск транспорта по типу (демонстрация полиморфизма) ---");
        java.util.List<Vehicle> cars = rentalSystem.findVehiclesByType("Легковой автомобиль");
        System.out.println("Найдено легковых автомобилей: " + cars.size());
        for (Vehicle car : cars) {
            // Полиморфизм - вызываем переопределенный метод
            System.out.println("  - " + car.getInfo());
        }
        
        // Демонстрация полиморфизма - вызов переопределенных методов
        System.out.println("\n--- Демонстрация полиморфизма (разные реализации calculateRentalCost) ---");
        Vehicle[] testVehicles = {car2, bike2, truck2};
        for (Vehicle vehicle : testVehicles) {
            // Полиморфизм - каждый класс по-своему вычисляет стоимость
            double cost = vehicle.calculateRentalCost(7);
            System.out.println(vehicle.getVehicleType() + " " + vehicle.getModel() + 
                             ": 7 дней = " + String.format("%.2f", cost) + " руб.");
        }
        
        // Возврат транспорта
        System.out.println("\n--- Возврат транспорта ---");
        rentalSystem.returnVehicle(car1);
        rentalSystem.returnVehicle(bike1);
        
        // Демонстрация Exception Handling - попытка вернуть неарендованный транспорт
        System.out.println("\n--- Попытка вернуть неарендованный транспорт ---");
        rentalSystem.returnVehicle(car2); // Ошибка - не был арендован
        
        // Финальное состояние
        System.out.println("\n--- Финальное состояние ---");
        rentalSystem.showAllVehicles();
        
        // Демонстрация работы с интерфейсом напрямую
        System.out.println("\n--- Работа через интерфейс Rentable (демонстрация интерфейса) ---");
        Rentable rentable = car2; // Полиморфизм - Car реализует Rentable
        try {
            if (rentable.isAvailableForRent()) {
                double cost = rentable.rent(3);
                System.out.println("Арендовано через интерфейс. Стоимость: " + 
                                 String.format("%.2f", cost) + " руб.");
                System.out.println("Статус: " + rentable.getAvailabilityStatus());
                rentable.returnVehicle();
            }
        } catch (RentalException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
        
        System.out.println("\n=== Демонстрация завершена ===");
    }
}

