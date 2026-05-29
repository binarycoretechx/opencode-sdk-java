package es.binarycore.opencode.sdk.core.exception;

/** Thrown when the server returns HTTP 404 Not Found. */
public class NotFoundException extends OpencodeApiException {
    public NotFoundException(int statusCode, String responseBody) {
        super("Not found (404): " + responseBody, statusCode, responseBody);
    }
}
