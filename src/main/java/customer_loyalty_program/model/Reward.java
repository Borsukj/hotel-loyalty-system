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

    //Required so Spring Boot can create the object.
    public Reward(){
    }

    public Reward(Long id, String name, String description, int pointsCost, boolean available) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.pointsCost = pointsCost;
        this.available = available;
    }


    //getters & setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getPointsCost() {
        return pointsCost;
    }

    public void setPointsCost(int pointsCost) {
        this.pointsCost = pointsCost;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
