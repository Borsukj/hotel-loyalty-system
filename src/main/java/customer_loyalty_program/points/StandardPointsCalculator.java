package customer_loyalty_program.points;
import customer_loyalty_program.model.Stay;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Standard earning rule: 10 points for every £1 spent.
 */

public class StandardPointsCalculator extends AbstractPointsCalculator {
    @Override
    protected BigDecimal getMultiplier() {
        return BigDecimal.ONE;
    }
}
