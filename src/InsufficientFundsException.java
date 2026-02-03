// Class extending custom Exception, requires error to be caught or declared using 'throws'
public class InsufficientFundsException extends Exception {
    // Constructor method for exception. Allows for getMessage() to call it.
    public InsufficientFundsException(String message) {
        super(message);
    }
}
