package es.binarycore.opencode.sdk.core.exception;

/** Thrown when the server returns HTTP 5xx. Retryable. */
public class InternalServerException extends OpencodeApiException {
    public InternalServerException(int statusCode, String responseBody) {
        super("Internal server error (" + statusCode + "): " + responseBody, statusCode, responseBody);
    }
}
