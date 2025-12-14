/**
 * Класс Car - легковой автомобиль
 * Демонстрирует Inheritance (наследование от Vehicle)
 * Демонстрирует реализацию Interface (Rentable)
 */
public class Car extends Vehicle implements Rentable {
    private int numberOfSeats;
    private String fuelType;
    private boolean isRented;
    
    public Car(String brand, String model, int year, double pricePerDay, 
               int numberOfSeats, String fuelType) {
        super(brand, model, year, pricePerDay);
        this.numberOfSeats = numberOfSeats;
        this.fuelType = fuelType;
        this.isRented = false;
    }
    
    // Реализация абстрактного метода из Vehicle
    @Override
    public String getVehicleType() {
        return "Легковой автомобиль";
    }
    
    // Реализация абстрактного метода из Vehicle
    @Override
    public double calculateRentalCost(int days) {
        if (days <= 0) {
            return 0;
        }
        // Скидка за длительную аренду
        double discount = days > 7 ? 0.1 : 0;
        return pricePerDay * days * (1 - discount);
    }
    
    // Реализация методов интерфейса Rentable
    @Override
    public double rent(int days) throws RentalException {
        // Демонстрация Exception Handling
        if (days <= 0 || days > 365) {
            throw new InvalidRentalPeriodException(days);
        }
        
        if (!isAvailable) {
            throw new VehicleNotAvailableException(getInfo());
        }
        
        if (isRented) {
            throw new RentalException("Автомобиль уже арендован: " + getInfo());
        }
        
        isRented = true;
        isAvailable = false;
        return calculateRentalCost(days);
    }
    
    @Override
    public void returnVehicle() {
        isRented = false;
        isAvailable = true;
        System.out.println("Автомобиль " + getInfo() + " успешно возвращен");
    }
    
    @Override
    public boolean isAvailableForRent() {
        return isAvailable && !isRented;
    }
    
    @Override
    public String getAvailabilityStatus() {
        if (isRented) {
            return "Арендован";
        } else if (isAvailable) {
            return "Доступен";
        } else {
            return "Недоступен";
        }
    }
    
    // Специфичные методы для Car
    public int getNumberOfSeats() {
        return numberOfSeats;
    }
    
    public String getFuelType() {
        return fuelType;
    }
    
    @Override
    public String getInfo() {
        return super.getInfo() + String.format(" [%d мест, %s]", numberOfSeats, fuelType);
    }
}

