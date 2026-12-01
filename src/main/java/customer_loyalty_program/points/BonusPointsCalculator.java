package customer_loyalty_program.points;

import java.math.BigDecimal;

/**
 * Bonus earning rule: double points, 20 points for every £1 spent.
 */

public class BonusPointsCalculator extends AbstractPointsCalculator{
    @Override
    protected BigDecimal getMultiplier() {
        return BigDecimal.valueOf(2);
    }
}
