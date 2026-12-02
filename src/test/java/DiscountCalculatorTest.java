import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DiscountCalculatorTest {

    private final DiscountCalculator discountCalculator = new DiscountCalculator();

    @ParameterizedTest
    @CsvSource({
            "99.99, 0",
            "100, 10",
            "499.99, 10",
            "500, 20"})
    void returnsCorrectDiscountAtBoundaries(BigDecimal amount, BigDecimal expectedDiscountPercentage){
         assertEquals(expectedDiscountPercentage, discountCalculator.calculateDiscount(amount));
    }

}
