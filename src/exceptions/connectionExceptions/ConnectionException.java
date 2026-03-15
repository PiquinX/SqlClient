package exceptions.connectionExceptions;

public class ConnectionException extends DataAccessException {
	public ConnectionException(String message, Throwable cause) {
        super(message, cause);
    }
	
	public ConnectionException(String message) {
        super(message);
    }
}
