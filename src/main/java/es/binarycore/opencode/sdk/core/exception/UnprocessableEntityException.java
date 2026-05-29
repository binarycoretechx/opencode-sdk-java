package es.binarycore.opencode.sdk.core.exception;

/** Thrown when the server returns HTTP 422 Unprocessable Entity. */
public class UnprocessableEntityException extends OpencodeApiException {
    public UnprocessableEntityException(int statusCode, String responseBody) {
        super("Unprocessable entity (422): " + responseBody, statusCode, responseBody);
    }
}
