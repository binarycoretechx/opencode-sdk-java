package es.binarycore.opencode.sdk.core.http;

import es.binarycore.opencode.sdk.core.exception.*;

import java.net.http.HttpResponse;

/**
 * Maps HTTP error status codes to typed {@link OpencodeApiException} subclasses.
 * Responses with status {@code < 400} are considered successful and pass through.
 */
public class ErrorHandler {

    /**
     * Checks the HTTP response status and throws a typed exception for error responses.
     *
     * @param response the HTTP response to check
     * @throws BadRequestException           on HTTP 400
     * @throws AuthenticationException       on HTTP 401
     * @throws PermissionDeniedException     on HTTP 403
     * @throws NotFoundException             on HTTP 404
     * @throws UnprocessableEntityException  on HTTP 422
     * @throws RateLimitException            on HTTP 429
     * @throws InternalServerException       on HTTP 5xx or any other 4xx
     */
    public void check(HttpResponse<String> response) {
        int status = response.statusCode();
        if (status < 400) {
            return;
        }
        String body = response.body();
        throw switch (status) {
            case 400 -> new BadRequestException(status, body);
            case 401 -> new AuthenticationException(status, body);
            case 403 -> new PermissionDeniedException(status, body);
            case 404 -> new NotFoundException(status, body);
            case 422 -> new UnprocessableEntityException(status, body);
            case 429 -> new RateLimitException(status, body);
            default  -> new InternalServerException(status, body);
        };
    }
}
