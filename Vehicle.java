/**
 * Абстрактный класс Vehicle - базовый класс для всех транспортных средств
 * Демонстрирует концепцию Abstract Class
 */
public abstract class Vehicle {
    protected String brand;
    protected String model;
    protected int year;
    protected double pricePerDay;
    protected boolean isAvailable;
    
    public Vehicle(String brand, String model, int year, double pricePerDay) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.pricePerDay = pricePerDay;
        this.isAvailable = true;
    }
    
    // Абстрактный метод - должен быть реализован в наследниках
    public abstract String getVehicleType();
    
    // Абстрактный метод для расчета стоимости аренды
    public abstract double calculateRentalCost(int days);
    
    // Обычный метод - общий для всех наследников
    public String getInfo() {
        return String.format("%s %s (%d) - %.2f руб/день", 
                           brand, model, year, pricePerDay);
    }
    
    public boolean isAvailable() {
        return isAvailable;
    }
    
    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }
    
    public String getBrand() {
        return brand;
    }
    
    public String getModel() {
        return model;
    }
    
    public int getYear() {
        return year;
    }
    
    public double getPricePerDay() {
        return pricePerDay;
    }
}

