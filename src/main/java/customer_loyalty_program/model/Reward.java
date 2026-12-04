package customer_loyalty_program.model;

/**
 * Represents a reward that can be redeemed with points.
 * Holds the reward's details such as the id, name, description, points cost and availability.
 * This is a plain data class and contains no business logic.
 */

public class Reward {
    private Long id;
    private String name;
    private String description;
    private int pointsCost;
    private boolean available;

    //constructors

    /**
     * Creates an empty reward.
     * Required so Spring Boot can create the object.
     */
    public Reward(){
    }

    /**
     * Creates a reward with all of its details.
     *
     * @param id          the reward's id
     * @param name        the reward's name
     * @param description the reward's description
     * @param pointsCost  the number of points needed to redeem the reward
     * @param available   whether the reward can currently be redeemed
     */

    public Reward(Long id, String name, String description, int pointsCost, boolean available) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.pointsCost = pointsCost;
        this.available = available;
    }

//getters & setters

    /**
     * Returns the reward's id.
     *
     * @return the reward's id
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the reward's id.
     *
     * @param id the reward's id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Returns the reward's name.
     *
     * @return the reward's name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the reward's name.
     *
     * @param name the reward's name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the reward's description.
     *
     * @return the reward's description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the reward's description.
     *
     * @param description the reward's description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Returns the number of points needed to redeem the reward.
     *
     * @return the number of points needed to redeem the reward
     */
    public int getPointsCost() {
        return pointsCost;
    }

    /**
     * Sets the number of points needed to redeem the reward.
     *
     * @param pointsCost the number of points needed to redeem the reward
     */
    public void setPointsCost(int pointsCost) {
        this.pointsCost = pointsCost;
    }

    /**
     * Returns whether the reward can currently be redeemed.
     *
     * @return whether the reward can currently be redeemed
     */
    public boolean isAvailable() {
        return available;
    }

    /**
     * Sets whether the reward can currently be redeemed.
     *
     * @param available whether the reward can currently be redeemed
     */
    public void setAvailable(boolean available) {
        this.available = available;
    }
}
