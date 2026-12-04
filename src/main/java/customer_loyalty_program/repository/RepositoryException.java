package customer_loyalty_program.repository;

/**
 * Exception class for repository-related errors.
 * Wraps underlying exceptions.
 */

public class RepositoryException extends RuntimeException {

    /**
     * Constructs a new exception that describes a failed database operation.
     *
     * @param message the detail message of the failure.
     * @param cause   the original exception that caused the failure, usually an SQLException.
     */
    public RepositoryException(String message, Throwable cause) {
        super(message, cause);
    }
}
