package points;

import customer_loyalty_program.model.Stay;
import customer_loyalty_program.points.BonusPointsCalculator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests for the BonusPointsCalculator class.
 * 20 points per £1, rounded down.
 */

class BonusPointsCalculatorTest {
    private BonusPointsCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new BonusPointsCalculator();
    }
    /**
     * Builds a stay with the given total amount, which is all the calculator needs
     */

    private Stay stayWithAmount(String amount) {
        Stay stay = new Stay();
        stay.setTotalAmount(new BigDecimal(amount));
        return stay;
    }

    @Test
    void bonusAmountGivesTwentyPointsPerPound() {
        //£45.50 x 20 = 910
        assertEquals(910, calculator.calculatePoints(stayWithAmount("45.50")));
    }

    @Test
    void zeroAmountGivesZeroPoints() {
        assertEquals(0, calculator.calculatePoints(stayWithAmount("0")));
    }

    @Test
    void partialPointsAreRoundedDown() {
        //£1.99 x 20 = 39.8, rounded down to 39.
        assertEquals(39, calculator.calculatePoints(stayWithAmount("1.99")));
    }

    @Test
    void negativeAmountThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculatePoints(stayWithAmount("-5.00")));
    }

    @Test
    void nullStayThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculatePoints(null));
    }

    @Test
    void stayWithNullAmountThrowsException() {
        Stay stay = new Stay();
        assertThrows(IllegalArgumentException.class, () -> calculator.calculatePoints(stay));
    }
}
