package exceptions.numberExceptions;

public class PositiveNumberException extends Exception {
	
	public PositiveNumberException() {
	}
	
	public PositiveNumberException(String message) {
		super(message); 
	}
	
	public PositiveNumberException(Throwable cause) {
		super(cause);
	}
	
	public PositiveNumberException(String message, Throwable cause) {
		super(message,cause);
	}
}
