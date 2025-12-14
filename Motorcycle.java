/**
 * Класс Motorcycle - мотоцикл
 * Демонстрирует Inheritance (наследование от Vehicle)
 * Демонстрирует реализацию Interface (Rentable)
 */
public class Motorcycle extends Vehicle implements Rentable {
    private int engineCapacity; // в кубических сантиметрах
    private boolean hasSidecar;
    private boolean isRented;
    
    public Motorcycle(String brand, String model, int year, double pricePerDay, 
                     int engineCapacity, boolean hasSidecar) {
        super(brand, model, year, pricePerDay);
        this.engineCapacity = engineCapacity;
        this.hasSidecar = hasSidecar;
        this.isRented = false;
    }
    
    // Реализация абстрактного метода из Vehicle
    @Override
    public String getVehicleType() {
        return "Мотоцикл";
    }
    
    // Реализация абстрактного метода из Vehicle
    @Override
    public double calculateRentalCost(int days) {
        if (days <= 0) {
            return 0;
        }
        // Мотоциклы дешевле, но без скидок
        double baseCost = pricePerDay * days;
        // Доплата за коляску
        if (hasSidecar) {
            baseCost += 500 * days;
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
            throw new RentalException("Мотоцикл уже арендован: " + getInfo());
        }
        
        isRented = true;
        isAvailable = false;
        return calculateRentalCost(days);
    }
    
    @Override
    public void returnVehicle() {
        isRented = false;
        isAvailable = true;
        System.out.println("Мотоцикл " + getInfo() + " успешно возвращен");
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
    
    // Специфичные методы для Motorcycle
    public int getEngineCapacity() {
        return engineCapacity;
    }
    
    public boolean hasSidecar() {
        return hasSidecar;
    }
    
    @Override
    public String getInfo() {
        String sidecarInfo = hasSidecar ? "с коляской" : "без коляски";
        return super.getInfo() + String.format(" [%d см³, %s]", engineCapacity, sidecarInfo);
    }
}

