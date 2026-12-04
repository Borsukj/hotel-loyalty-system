package customer_loyalty_program.model;

import java.time.LocalDate;

/**
 * Represents a transaction of points for a member.
 * Holds the transaction's details such as the member's id, transaction type, points, transaction date and description.
 * This is a plain data class and contains no business logic.
 */

public class PointsTransaction {
    private Long id;
    private Long memberId;
    private TransactionType type;
    private int points;
    private LocalDate transactionDate;
    private String description;

    //Required so Spring Boot can create the object.
    public PointsTransaction(){
    }

    public PointsTransaction(Long id, Long memberId, TransactionType type, int points, LocalDate transactionDate, String description) {
        this.id = id;
        this.memberId = memberId;
        this.type = type;
        this.points = points;
        this.transactionDate = transactionDate;
        this.description = description;
    }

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

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public LocalDate getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDate transactionDate) {
        this.transactionDate = transactionDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
