/**
 * Класс Truck - грузовик
 * Демонстрирует Inheritance (наследование от Vehicle)
 * Демонстрирует реализацию Interface (Rentable)
 */
public class Truck extends Vehicle implements Rentable {
    private double loadCapacity; // грузоподъемность в тоннах
    private int numberOfAxles;
    private boolean isRented;
    
    public Truck(String brand, String model, int year, double pricePerDay, 
                double loadCapacity, int numberOfAxles) {
        super(brand, model, year, pricePerDay);
        this.loadCapacity = loadCapacity;
        this.numberOfAxles = numberOfAxles;
        this.isRented = false;
    }
    
    // Реализация абстрактного метода из Vehicle
    @Override
    public String getVehicleType() {
        return "Грузовик";
    }
    
    // Реализация абстрактного метода из Vehicle
    @Override
    public double calculateRentalCost(int days) {
        if (days <= 0) {
            return 0;
        }
        // Грузовики дороже, скидка только за аренду более 30 дней
        double baseCost = pricePerDay * days;
        if (days > 30) {
            baseCost *= 0.85; // 15% скидка
        }
        return baseCost;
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
            throw new RentalException("Грузовик уже арендован: " + getInfo());
        }
        
        isRented = true;
        isAvailable = false;
        return calculateRentalCost(days);
    }
    
    @Override
    public void returnVehicle() {
        isRented = false;
        isAvailable = true;
        System.out.println("Грузовик " + getInfo() + " успешно возвращен");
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
    
    // Специфичные методы для Truck
    public double getLoadCapacity() {
        return loadCapacity;
    }
    
    public int getNumberOfAxles() {
        return numberOfAxles;
    }
    
    @Override
    public String getInfo() {
        return super.getInfo() + String.format(" [%.1f т, %d осей]", loadCapacity, numberOfAxles);
    }
}

