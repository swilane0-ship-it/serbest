import java.util.ArrayList;
import java.util.List;

/**
 * Главный класс RentalSystem - демонстрирует все концепции ООП
 * Демонстрирует Polymorphism (полиморфизм)
 */
public class RentalSystem {
    private List<Vehicle> vehicles;
    private List<Rentable> rentedVehicles;
    
    public RentalSystem() {
        this.vehicles = new ArrayList<>();
        this.rentedVehicles = new ArrayList<>();
    }
    
    /**
     * Добавить транспортное средство в систему
     * Демонстрирует полиморфизм - принимаем любой Vehicle
     */
    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
        System.out.println("Добавлено: " + vehicle.getVehicleType() + " - " + vehicle.getInfo());
    }
    
    /**
     * Арендовать транспортное средство
     * Демонстрирует полиморфизм - работаем через интерфейс Rentable
     */
    public void rentVehicle(Rentable rentable, int days) {
        try {
            // Демонстрация Exception Handling
            if (!rentable.isAvailableForRent()) {
                throw new VehicleNotAvailableException(rentable.getAvailabilityStatus());
            }
            
            double cost = rentable.rent(days);
            rentedVehicles.add(rentable);
            System.out.println("✓ Успешно арендовано на " + days + " дней. Стоимость: " + 
                             String.format("%.2f", cost) + " руб.");
        } catch (RentalException e) {
            // Обработка исключений
            System.err.println("✗ Ошибка аренды: " + e.getMessage());
        } catch (Exception e) {
            // Обработка неожиданных исключений
            System.err.println("✗ Неожиданная ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Вернуть транспортное средство
     * Демонстрирует полиморфизм
     */
    public void returnVehicle(Rentable rentable) {
        try {
            if (rentedVehicles.contains(rentable)) {
                rentable.returnVehicle();
                rentedVehicles.remove(rentable);
            } else {
                throw new RentalException("Это транспортное средство не было арендовано через систему");
            }
        } catch (RentalException e) {
            System.err.println("✗ Ошибка возврата: " + e.getMessage());
        }
    }
    
    /**
     * Показать все доступные транспортные средства
     * Демонстрирует полиморфизм - обрабатываем разные типы через базовый класс
     */
    public void showAvailableVehicles() {
        System.out.println("\n=== Доступные транспортные средства ===");
        boolean hasAvailable = false;
        
        for (Vehicle vehicle : vehicles) {
            // Полиморфизм - вызываем метод, который переопределен в каждом классе
            if (vehicle.isAvailable()) {
                System.out.println("- " + vehicle.getVehicleType() + ": " + vehicle.getInfo());
                hasAvailable = true;
            }
        }
        
        if (!hasAvailable) {
            System.out.println("Нет доступных транспортных средств");
        }
    }
    
    /**
     * Показать все транспортные средства
     * Демонстрирует полиморфизм
     */
    public void showAllVehicles() {
        System.out.println("\n=== Все транспортные средства ===");
        for (Vehicle vehicle : vehicles) {
            // Полиморфизм - каждый класс по-своему реализует getInfo()
            String status = vehicle.isAvailable() ? "Доступен" : "Недоступен";
            System.out.println("- " + vehicle.getVehicleType() + ": " + 
                             vehicle.getInfo() + " [" + status + "]");
        }
    }
    
    /**
     * Получить список всех транспортных средств
     * Демонстрирует полиморфизм - возвращаем список базового типа
     */
    public List<Vehicle> getAllVehicles() {
        return new ArrayList<>(vehicles);
    }
    
    /**
     * Найти транспортное средство по типу
     * Демонстрирует полиморфизм
     */
    public List<Vehicle> findVehiclesByType(String type) {
        List<Vehicle> result = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            // Полиморфизм - используем переопределенный метод getVehicleType()
            if (vehicle.getVehicleType().equalsIgnoreCase(type)) {
                result.add(vehicle);
            }
        }
        return result;
    }
}

