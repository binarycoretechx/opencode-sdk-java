package es.binarycore.opencode.sdk.core.exception;

/** Thrown when the server returns HTTP 429 Too Many Requests. Retryable. */
public class RateLimitException extends OpencodeApiException {
    public RateLimitException(int statusCode, String responseBody) {
        super("Rate limit exceeded (429): " + responseBody, statusCode, responseBody);
    }
}
