package es.binarycore.opencode.sdk.core.exception;

/**
 * Base exception for all Opencode SDK errors.
 * Subclasses map to specific HTTP status codes or connection failures.
 */
public abstract class OpencodeApiException extends RuntimeException {

    private final Integer statusCode;
    private final String responseBody;

    protected OpencodeApiException(String message, Integer statusCode, String responseBody) {
        super(message);
        this.statusCode = statusCode;
        this.responseBody = responseBody;
    }

    protected OpencodeApiException(String message, Throwable cause) {
        super(message, cause);
        this.statusCode = null;
        this.responseBody = null;
    }

    /**
     * Returns the HTTP status code, or {@code null} if no HTTP response was received.
     */
    public Integer getStatusCode() {
        return statusCode;
    }

    /**
     * Returns the raw HTTP response body, or {@code null} if no HTTP response was received.
     */
    public String getResponseBody() {
        return responseBody;
    }
}
