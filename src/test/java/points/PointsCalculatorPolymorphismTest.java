package points;

import customer_loyalty_program.model.Stay;
import customer_loyalty_program.points.AbstractPointsCalculator;
import customer_loyalty_program.points.BonusPointsCalculator;
import customer_loyalty_program.points.PointsCalculator;
import customer_loyalty_program.points.StandardPointsCalculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

/**
 * Tests that shows inheritance and polymorphism in the points calculator.
 * Both calculators extend AbstractPointsCalculator and implement PointsCalculator.
 * The same method call gives different results depending on the object used.
 */

class PointsCalculatorPolymorphismTest {
    private PointsCalculator standard;
    private PointsCalculator bonus;
    private Stay stay;

    @BeforeEach
    void setUp() {
        standard = new StandardPointsCalculator();
        bonus = new BonusPointsCalculator();
        stay = new Stay();
        stay.setTotalAmount(new BigDecimal("100.00"));
    }

    @Test
    void sameCallGivesDifferentResultsForEachCalculator(){
        assertEquals(1000, standard.calculatePoints(stay));
        assertEquals(2000, bonus.calculatePoints(stay));
    }

    @Test
    void bonusCalculatorGivesDoubleTheStandardPoints(){
        assertEquals(standard.calculatePoints(stay) * 2, bonus.calculatePoints(stay));
    }

    @Test
    void bothCalculatorsArePointsCalculator(){
        assertInstanceOf(AbstractPointsCalculator.class, standard);
        assertInstanceOf(AbstractPointsCalculator.class, bonus);
    }
}
