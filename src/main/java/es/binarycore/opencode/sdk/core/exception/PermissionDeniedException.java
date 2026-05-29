package es.binarycore.opencode.sdk.core.exception;

/** Thrown when the server returns HTTP 403 Forbidden. */
public class PermissionDeniedException extends OpencodeApiException {
    public PermissionDeniedException(int statusCode, String responseBody) {
        super("Permission denied (403): " + responseBody, statusCode, responseBody);
    }
}
