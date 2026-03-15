package exceptions.connectionExceptions;

public class RepeatedConexionException extends DataAccessException {
	public RepeatedConexionException(String message, Throwable cause) {
        super(message, cause);
    }
	
	public RepeatedConexionException(String message) {
        super(message);
    }
}
