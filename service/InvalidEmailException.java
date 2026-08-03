// A custom exception. It behaves exactly like a normal Exception,
// we're just giving it a name that describes exactly what went wrong.
public class InvalidEmailException extends Exception {
    public InvalidEmailException(String message) {
        super(message);
    }
}