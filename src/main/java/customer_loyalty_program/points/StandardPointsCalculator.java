package customer_loyalty_program.points;

import java.math.BigDecimal;

/**
 * Standard earning rule: 10 points for every £1 spent.
 */

public class StandardPointsCalculator extends AbstractPointsCalculator {
    @Override
    protected BigDecimal getMultiplier() {
        return BigDecimal.ONE;
    }
}
