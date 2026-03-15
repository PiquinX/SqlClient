package exceptions.stringExceptions;

public class OnlyNumbersStringException extends Exception {
	
	public OnlyNumbersStringException() {
	}
	
	public OnlyNumbersStringException(String message) {
		super(message); 
	}
	
	public OnlyNumbersStringException(Throwable cause) {
		super(cause);
	}
	
	public OnlyNumbersStringException(String message, Throwable cause) {
		super(message,cause);
	}
}
