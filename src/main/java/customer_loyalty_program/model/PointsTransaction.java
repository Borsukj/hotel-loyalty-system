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

    /**
     * Creates an empty points transaction.
     * Required so Spring Boot can create the object.
     */
    public PointsTransaction(){
    }

    /**
     * Creates a points transaction with all of its details.
     *
     * @param id              the transaction's id
     * @param memberId        the id of the member the transaction belongs to
     * @param type            the transaction type, EARN or REDEEM
     * @param points          the number of points in the transaction
     * @param transactionDate the date of the transaction
     * @param description     a short description of the transaction
     */

    public PointsTransaction(Long id, Long memberId, TransactionType type, int points, LocalDate transactionDate, String description) {
        this.id = id;
        this.memberId = memberId;
        this.type = type;
        this.points = points;
        this.transactionDate = transactionDate;
        this.description = description;
    }
    //getters & setters

    /**
     * Returns the transaction's id.
     *
     * @return the transaction's id
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the transaction's id.
     *
     * @param id the transaction's id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Returns the id of the member the transaction belongs to.
     *
     * @return the id of the member the transaction belongs to
     */
    public Long getMemberId() {
        return memberId;
    }

    /**
     * Sets the id of the member the transaction belongs to.
     *
     * @param memberId the id of the member the transaction belongs to
     */
    public void setMemberId(Long memberId) {
        this.memberId = memberId;
    }

    /**
     * Returns the transaction type, EARN or REDEEM.
     *
     * @return the transaction type, EARN or REDEEM
     */
    public TransactionType getType() {
        return type;
    }

    /**
     * Sets the transaction type, EARN or REDEEM.
     *
     * @param type the transaction type, EARN or REDEEM
     */
    public void setType(TransactionType type) {
        this.type = type;
    }

    /**
     * Returns the number of points in the transaction.
     *
     * @return the number of points in the transaction
     */
    public int getPoints() {
        return points;
    }

    /**
     * Sets the number of points in the transaction.
     *
     * @param points the number of points in the transaction
     */
    public void setPoints(int points) {
        this.points = points;
    }

    /**
     * Returns the date of the transaction.
     *
     * @return the date of the transaction
     */
    public LocalDate getTransactionDate() {
        return transactionDate;
    }

    /**
     * Sets the date of the transaction.
     *
     * @param transactionDate the date of the transaction
     */
    public void setTransactionDate(LocalDate transactionDate) {
        this.transactionDate = transactionDate;
    }

    /**
     * Returns a short description of the transaction.
     *
     * @return a short description of the transaction
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets a short description of the transaction.
     *
     * @param description a short description of the transaction
     */
    public void setDescription(String description) {
        this.description = description;
    }
}

