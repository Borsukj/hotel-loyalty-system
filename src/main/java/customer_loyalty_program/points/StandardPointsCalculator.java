package customer_loyalty_program.points;
import customer_loyalty_program.model.Stay;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class StandardPointsCalculator implements PointsCalculator {
    private static final BigDecimal POINTS_PER_POUND = BigDecimal.valueOf(10);

    @Override
    public int calculatePoints(Stay stay) {
        if (stay == null) {
            throw new IllegalArgumentException("Stay cannot be null");
        }
        if (stay.getTotalAmount().signum() < 0) {
            throw new IllegalArgumentException("Total amount cannot be negative");
        }
        //Round down so that a member never earns more points than they spent
        return stay.getTotalAmount()
                .multiply(POINTS_PER_POUND)
                .setScale(0, RoundingMode.DOWN)
                .intValue();
    }
}
