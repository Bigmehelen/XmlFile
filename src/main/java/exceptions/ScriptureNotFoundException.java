package exceptions;

public class ScriptureNotFoundException extends RuntimeException {
    public ScriptureNotFoundException(String message) {
        super(message);
    }
}
