package exceptions.connectionExceptions;

public class QueryException extends DataAccessException {
	public QueryException(String message, Throwable cause) {
        super(message, cause);
    }
}
