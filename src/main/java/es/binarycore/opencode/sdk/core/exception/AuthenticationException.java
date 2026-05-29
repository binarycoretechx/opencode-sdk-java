package es.binarycore.opencode.sdk.core.exception;

/** Thrown when the server returns HTTP 401 Unauthorized. */
public class AuthenticationException extends OpencodeApiException {
    public AuthenticationException(int statusCode, String responseBody) {
        super("Authentication error (401): " + responseBody, statusCode, responseBody);
    }
}
