package exceptions.stringExceptions;

public class EmptyStringException extends Exception {
	
	public EmptyStringException() {
	}
	
	public EmptyStringException(String message) {
		super(message); 
	}
	
	public EmptyStringException(Throwable cause) {
		super(cause);
	}
	
	public EmptyStringException(String message, Throwable cause) {
		super(message,cause);
	}

}
