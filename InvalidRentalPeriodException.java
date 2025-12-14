/**
 * Исключение для невалидного периода аренды
 * Демонстрирует Exception Handling
 */
public class InvalidRentalPeriodException extends RentalException {
    public InvalidRentalPeriodException(int days) {
        super("Некорректный период аренды: " + days + " дней. Минимум 1 день, максимум 365 дней.");
    }
}

