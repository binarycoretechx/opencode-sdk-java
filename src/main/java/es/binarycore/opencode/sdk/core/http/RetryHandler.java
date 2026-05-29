package es.binarycore.opencode.sdk.core.http;

import es.binarycore.opencode.sdk.core.exception.ApiConnectionException;
import es.binarycore.opencode.sdk.core.exception.InternalServerException;
import es.binarycore.opencode.sdk.core.exception.OpencodeApiException;
import es.binarycore.opencode.sdk.core.exception.RateLimitException;
import lombok.extern.slf4j.Slf4j;

import java.util.Set;

/**
 * Executes an action with automatic retries and exponential backoff.
 *
 * <p>Retryable conditions:
 * <ul>
 *   <li>{@link ApiConnectionException} — no response received</li>
 *   <li>{@link RateLimitException} — HTTP 429</li>
 *   <li>{@link InternalServerException} — HTTP 5xx</li>
 *   <li>HTTP 408 or 409 (wrapped in {@link InternalServerException} or mapped specifically)</li>
 * </ul>
 *
 * <p>Backoff formula: {@code 500ms * 2^attempt}, capped at 16 seconds.
 */
@Slf4j
public class RetryHandler {

    private static final Set<Integer> RETRYABLE_STATUS_CODES = Set.of(408, 409);
    private static final long BASE_DELAY_MS = 500L;
    private static final long MAX_DELAY_MS = 16_000L;

    private final int maxRetries;

    public RetryHandler(int maxRetries) {
        this.maxRetries = maxRetries;
    }

    /**
     * Executes the given supplier, retrying on transient failures up to {@code maxRetries} times.
     *
     * @param action the action to execute
     * @param <T>    the return type
     * @return the result of the action
     * @throws OpencodeApiException if all retries are exhausted or the error is not retryable
     */
    public <T> T execute(ThrowingSupplier<T> action) {
        int attempt = 0;
        while (true) {
            try {
                return action.get();
            } catch (OpencodeApiException ex) {
                if (!isRetryable(ex) || attempt >= maxRetries) {
                    throw ex;
                }
                long delayMs = Math.min(BASE_DELAY_MS * (1L << attempt), MAX_DELAY_MS);
                log.warn("Retry {}/{} in {}ms — {}", attempt + 1, maxRetries, delayMs, ex.getMessage());
                sleep(delayMs);
                attempt++;
            } catch (Exception ex) {
                throw new ApiConnectionException("Unexpected error during request: " + ex.getMessage(), ex);
            }
        }
    }

    private boolean isRetryable(OpencodeApiException ex) {
        if (ex instanceof ApiConnectionException) {
            return true;
        }
        if (ex instanceof RateLimitException) {
            return true;
        }
        if (ex instanceof InternalServerException) {
            return true;
        }
        Integer status = ex.getStatusCode();
        return status != null && RETRYABLE_STATUS_CODES.contains(status);
    }

    private void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException ie) {
            Thread.currentThread().interrupt();
        }
    }
}
