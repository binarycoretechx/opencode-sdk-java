package es.binarycore.opencode.sdk.core.exception;

/** Thrown when the server returns HTTP 400 Bad Request. */
public class BadRequestException extends OpencodeApiException {
    public BadRequestException(int statusCode, String responseBody) {
        super("Bad request (400): " + responseBody, statusCode, responseBody);
    }
}
