package exceptions.stringExceptions;

public class OnlyLettersStringException extends Exception {
	
	public OnlyLettersStringException() {
	}
	
	public OnlyLettersStringException(String message) {
		super(message); 
	}
	
	public OnlyLettersStringException(Throwable cause) {
		super(cause);
	}
	
	public OnlyLettersStringException(String message, Throwable cause) {
		super(message,cause);
	}
}
