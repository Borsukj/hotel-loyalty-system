package customer_loyalty_program.points;

import customer_loyalty_program.model.Stay;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Shared behaviour for all point earning rules.
 * Base rate = 10 points per £1 spent.
 * Each subclass has a multiplier to apply to the base rate, and this class rounds down to the nearest whole number.
 * Rounded down: partial points are never rounded up.
 */
public abstract class AbstractPointsCalculator implements PointsCalculator {
    protected static final BigDecimal POINTS_PER_POUND = BigDecimal.valueOf(10);

    /**
     * Returns the multiplier to apply to the base rate.
     *
     * @return the multiplier where 1 is the standard rate.
     */

    protected abstract BigDecimal getMultiplier();

    @Override
    public final int calculatePoints(Stay stay) {
        if (stay == null || stay.getTotalAmount() == null) {
            throw new IllegalArgumentException("Stay or total amount cannot be null");
        }
        if (stay.getTotalAmount().signum() < 0) {
            throw new IllegalArgumentException("Total amount cannot be negative");
        }
        //Rounded down: partial points are never rounded up
        return stay.getTotalAmount()
                .multiply(POINTS_PER_POUND)
                .multiply(getMultiplier())
                .setScale(0, RoundingMode.DOWN)
                .intValue();
    }
}
