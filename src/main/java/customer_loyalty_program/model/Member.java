package customer_loyalty_program.model;

/**
 * Represents a member of the hotel loyalty programme.
 * Holds the member's contact details and current points balance.
 * This is a plain data class and contains no business logic.
 */

public class Member {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private int pointsBalance;

    /**
     * Creates a new member object.
     * Default constructor required for Spring Boot to create the object.
     */
    public Member(){
    }

    /**
     * Creates a new member object with the given details.
     *
     * @param id the member's id
     * @param firstName the member's first name
     * @param lastName the member's last name
     * @param email the member's email address
     * @param phoneNumber the member's phone number
     * @param pointsBalance the member's current points balance
     */

    public Member(Long id, String firstName, String lastName, String email, String phoneNumber, int pointsBalance) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.pointsBalance = pointsBalance;
    }

    //getters & setters

    /**
     * Returns the member's id.
     *
     * @return the member's id
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the member's id.
     *
     * @param id the member's id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Returns the member's first name.
     *
     * @return the member's first name
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Sets the member's first name.
     *
     * @param firstName the member's first name
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Returns the member's last name.
     *
     * @return the member's last name
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Sets the member's last name.
     *
     * @param lastName the member's last name
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * Returns the member's email address.
     *
     * @return the member's email address
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the member's email address.
     *
     * @param email the member's email address
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Returns the member's phone number.
     *
     * @return the member's phone number
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Sets the member's phone number.
     *
     * @param phoneNumber the member's phone number
     */
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    /**
     * Returns the member's current points balance.
     *
     * @return the member's current points balance
     */
    public int getPointsBalance() {
        return pointsBalance;
    }

    /**
     * Sets the member's current points balance.
     *
     * @param pointsBalance the member's current points balance
     */
    public void setPointsBalance(int pointsBalance) {
        this.pointsBalance = pointsBalance;
    }
}
