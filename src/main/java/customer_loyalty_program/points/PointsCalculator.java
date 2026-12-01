package customer_loyalty_program.points;

import customer_loyalty_program.model.Stay;

/**
 * Defines how points are calculated for a stay.
 * Each earning rule implements this interface, so the code that awards points can work with any rule without knowing which one it is using.
 */

public interface PointsCalculator {

    /**
     * Calculates the points earned for a stay.
     *
     * @param stay The stay for which points are being calculated.
     * @return The whole number of points earned for the stay.
     * @throws IllegalArgumentException if the stay is null or negative.
     */

    int calculatePoints(Stay stay);
}
