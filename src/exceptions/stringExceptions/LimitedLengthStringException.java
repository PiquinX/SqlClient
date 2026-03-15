package exceptions.stringExceptions;

public class LimitedLengthStringException extends Exception {
	
	public LimitedLengthStringException() {
	}
	
	public LimitedLengthStringException(String message) {
		super(message); 
	}
	
	public LimitedLengthStringException(Throwable cause) {
		super(cause);
	}
	
	public LimitedLengthStringException(String message, Throwable cause) {
		super(message,cause);
	}
	
}
