package customer_loyalty_program.points;

import customer_loyalty_program.model.Stay;

import java.math.RoundingMode;
import java.math.BigDecimal;

/**
 * Bonus earning rule: double points, whcih is 20 points for every £1 spent.
 * Partial points are rounded down to the nearest whole number.
 */

public class BonusPointsCalculator implements PointsCalculator{
    private static final BigDecimal BONUS_POINTS_PER_POUND = BigDecimal.valueOf(10);
    private static final BigDecimal BONUS_MULTIPLIER = BigDecimal.valueOf(2);

    @Override
    public int calculatePoints(Stay stay) {
        if (stay== null || stay.getTotalAmount() == null){
            throw new IllegalArgumentException("Stay or total amount cannot be null");
        }
        if (stay.getTotalAmount().signum() <= 0){
            throw new IllegalArgumentException("Total amount cannot be negative");
        }
        return stay.getTotalAmount()
                .multiply(BONUS_POINTS_PER_POUND)
                .multiply(BONUS_MULTIPLIER)
                .setScale(0, RoundingMode.DOWN)
                .intValue();
    }
}
