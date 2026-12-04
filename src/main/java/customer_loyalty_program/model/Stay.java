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
    //Required so Spring Boot can create the object.
    public Stay(){
    }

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
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getMemberId() {
        return memberId;
    }

    public void setMemberId(Long memberId) {
        this.memberId = memberId;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public int getPointsEarned() {
        return pointsEarned;
    }

    public void setPointsEarned(int pointsEarned) {
        this.pointsEarned = pointsEarned;
    }
}
