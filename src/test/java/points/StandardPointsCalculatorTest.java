package points;

import customer_loyalty_program.model.Stay;
import customer_loyalty_program.points.StandardPointsCalculator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests for the StandardPointsCalculator class.
 * 10 points per £1, rounded down.
 */

class StandardPointsCalculatorTest {
    private StandardPointsCalculator calculator;

    //A fresh instance of the calculator created for each test.
    @BeforeEach
    void setUp() {
        calculator = new StandardPointsCalculator();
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
    void normalAmountGivesTenPointsPerPound() {
        //£45.50 x 10 = 455
        assertEquals(455, calculator.calculatePoints(stayWithAmount("45.50")));
    }

    @Test
    void zeroAmountGivesZeroPoints() {
        assertEquals(0, calculator.calculatePoints(stayWithAmount("0.00")));
    }

    @Test
    void partialPointsAreRoundedDown() {
        //£1.99 x 10 = 19.9 points, which must round down to 19, not 20.
        assertEquals(19, calculator.calculatePoints(stayWithAmount("1.99")));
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
        Stay stay = new Stay(); //totalAmount is left null
        assertThrows(IllegalArgumentException.class, () -> calculator.calculatePoints(stay));
    }
}
