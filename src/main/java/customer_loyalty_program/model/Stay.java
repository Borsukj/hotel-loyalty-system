package customer_loyalty_program.model;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Represents a stay at the hotel.
 * Holds the stay's details such as the member's id, check-in and check-out dates, room type, total amount and points earned.
 * This is a plain data class and contains no business logic.
 */

public class Stay {

    private Long id;
    private Long memberId;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private String roomType;
    private BigDecimal totalAmount;
    private int pointsEarned;


    //constructs

    /**
     * Creates an empty stay.
     * Required so Spring Boot can create the object.
     */
    public Stay(){
    }

    /**
     * Creates a stay with all of its details.
     *
     * @param id           the stay's id
     * @param memberId     the id of the member who made the stay
     * @param checkInDate  the check-in date
     * @param checkOutDate the check-out date
     * @param roomType     the type of room booked
     * @param totalAmount  the total amount paid for the stay, in pounds
     * @param pointsEarned the points earned for the stay
     */

    public Stay(Long id, Long memberId, LocalDate checkInDate, LocalDate checkOutDate, String roomType, BigDecimal totalAmount, int pointsEarned) {
        this.id = id;
        this.memberId = memberId;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.roomType = roomType;
        this.totalAmount = totalAmount;
        this.pointsEarned = pointsEarned;
    }

    //getters & setters

    /**
     * Returns the stay's id.
     *
     * @return the stay's id
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the stay's id.
     *
     * @param id the stay's id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Returns the id of the member who made the stay.
     *
     * @return the id of the member who made the stay
     */
    public Long getMemberId() {
        return memberId;
    }

    /**
     * Sets the id of the member who made the stay.
     *
     * @param memberId the id of the member who made the stay
     */
    public void setMemberId(Long memberId) {
        this.memberId = memberId;
    }

    /**
     * Returns the check-in date.
     *
     * @return the check-in date
     */
    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    /**
     * Sets the check-in date.
     *
     * @param checkInDate the check-in date
     */
    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }

    /**
     * Returns the check-out date.
     *
     * @return the check-out date
     */
    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    /**
     * Sets the check-out date.
     *
     * @param checkOutDate the check-out date
     */
    public void setCheckOutDate(LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    /**
     * Returns the type of room booked.
     *
     * @return the type of room booked
     */
    public String getRoomType() {
        return roomType;
    }

    /**
     * Sets the type of room booked.
     *
     * @param roomType the type of room booked
     */
    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    /**
     * Returns the total amount paid for the stay, in pounds.
     *
     * @return the total amount paid for the stay, in pounds
     */
    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    /**
     * Sets the total amount paid for the stay, in pounds.
     *
     * @param totalAmount the total amount paid for the stay, in pounds
     */
    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    /**
     * Returns the points earned for the stay.
     *
     * @return the points earned for the stay
     */
    public int getPointsEarned() {
        return pointsEarned;
    }

    /**
     * Sets the points earned for the stay.
     *
     * @param pointsEarned the points earned for the stay
     */
    public void setPointsEarned(int pointsEarned) {
        this.pointsEarned = pointsEarned;
    }
}
