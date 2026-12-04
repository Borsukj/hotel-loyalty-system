package customer_loyalty_program.repository;

/**
 * Exception class for repository-related errors.
 * Wraps underlying exceptions.
 */

public class RepositoryException extends RuntimeException {

    public RepositoryException(String message, Throwable cause) {
        super(message, cause);
    }
}
