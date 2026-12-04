package customer_loyalty_program.model;

/**
 * Represents a member of the hotel loyalty programme.
 * Holds the member's contact details and current points balance.
 * This is a plain data class and contains no business logic.
 * 
 * @param id the member's id
 * @param firstName the member's first name
 * @param lastName the member's last name
 * @param email the member's email address
 * @param phoneNumber the member's phone number
 * @param pointsBalance the member's current points balance
 */

public class Member {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private int pointsBalance;

    //constructors

    //Required so Spring Boot can create the object.
    public Member(){
    }

    public Member(Long id, String firstName, String lastName, String email, String phoneNumber, int pointsBalance) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.pointsBalance = pointsBalance;
    }

    //getters & setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public int getPointsBalance() {
        return pointsBalance;
    }

    public void setPointsBalance(int pointsBalance) {
        this.pointsBalance = pointsBalance;
    }
}
