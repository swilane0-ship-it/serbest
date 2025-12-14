/**
 * Интерфейс Rentable - определяет контракт для арендуемых объектов
 * Демонстрирует концепцию Interface
 */
public interface Rentable {
    /**
     * Арендовать транспортное средство
     * @param days количество дней аренды
     * @return стоимость аренды
     * @throws RentalException если аренда невозможна
     */
    double rent(int days) throws RentalException;
    
    /**
     * Вернуть транспортное средство
     */
    void returnVehicle();
    
    /**
     * Проверить доступность для аренды
     * @return true если доступно
     */
    boolean isAvailableForRent();
    
    /**
     * Получить информацию о доступности
     * @return строка с информацией
     */
    String getAvailabilityStatus();
}

