package es.binarycore.opencode.sdk.core.http;

/**
 * Functional interface for a supplier that can throw checked exceptions,
 * used by {@link RetryHandler} to wrap retryable actions.
 *
 * @param <T> the return type
 */
@FunctionalInterface
public interface ThrowingSupplier<T> {
    T get() throws Exception;
}
