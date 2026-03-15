package exceptions.connectionExceptions;

public class TransactionException extends DataAccessException {
	public TransactionException(String message, Throwable cause) {
        super(message, cause);
	}
}
