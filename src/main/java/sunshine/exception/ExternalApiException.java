package sunshine.exception;

public class ExternalApiException extends RuntimeException {

    public ExternalApiException() {
        super("External API Call failed");
    }

    public ExternalApiException(String message) {
        super(message);
    }

    public ExternalApiException(String message, Throwable cause) {
        super(message, cause);
    }
}
