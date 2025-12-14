/**
 * Специализированное исключение для случая, когда транспорт недоступен
 * Демонстрирует Exception Handling с наследованием исключений
 */
public class VehicleNotAvailableException extends RentalException {
    public VehicleNotAvailableException(String vehicleInfo) {
        super("Транспортное средство недоступно для аренды: " + vehicleInfo);
    }
}

