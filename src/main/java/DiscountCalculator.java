import java.math.BigDecimal;

public class DiscountCalculator {
    private final BigDecimal ZERO = BigDecimal.ZERO;
    private final BigDecimal TEN = BigDecimal.valueOf(10);
    private final BigDecimal TWENTY = BigDecimal.valueOf(20);

    public BigDecimal calculateDiscount(BigDecimal amount) {
        if (compareWith(amount, 100) == -1) {
            return ZERO;
        } else if (compareWith(amount, 500) == -1) {
            return TEN;
        } else {
            return TWENTY;
        }
    }

    private int compareWith(BigDecimal amount, int value) {
        return amount.compareTo(BigDecimal.valueOf(value));
    }

}
