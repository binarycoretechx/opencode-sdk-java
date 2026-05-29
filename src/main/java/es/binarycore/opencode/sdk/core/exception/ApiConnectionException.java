package es.binarycore.opencode.sdk.core.exception;

/**
 * Thrown when no HTTP response was received — network error, timeout, or JSON parse failure.
 * Retryable.
 */
public class ApiConnectionException extends OpencodeApiException {

    public ApiConnectionException(String message, Throwable cause) {
        super(message, cause);
    }

    public ApiConnectionException(String message) {
        super(message, (Throwable) null);
    }
}
