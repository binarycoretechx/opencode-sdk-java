package es.binarycore.opencode.sdk.core.http;

import es.binarycore.opencode.sdk.core.exception.InternalServerException;
import es.binarycore.opencode.sdk.core.exception.NotFoundException;
import es.binarycore.opencode.sdk.core.exception.RateLimitException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

class RetryHandlerTest {

    @Test
    void execute_successOnFirstAttempt_returnsResult() throws Exception {
        // Given
        var handler = new RetryHandler(2);
        ThrowingSupplier<String> action = mock(ThrowingSupplier.class);
        when(action.get()).thenReturn("ok");

        // When
        var result = handler.execute(action);

        // Then
        assertThat(result).isEqualTo("ok");
        verify(action, times(1)).get();
    }

    @Test
    void execute_retriesOnRateLimit_succeedsAfterRetry() throws Exception {
        // Given
        var handler = new RetryHandler(2);
        ThrowingSupplier<String> action = mock(ThrowingSupplier.class);
        when(action.get())
                .thenThrow(new RateLimitException(429, "slow down"))
                .thenReturn("ok");

        // When
        var result = handler.execute(action);

        // Then
        assertThat(result).isEqualTo("ok");
        verify(action, times(2)).get();
    }

    @Test
    void execute_retriesOnInternalServerError_succeedsAfterRetry() throws Exception {
        // Given
        var handler = new RetryHandler(2);
        ThrowingSupplier<String> action = mock(ThrowingSupplier.class);
        when(action.get())
                .thenThrow(new InternalServerException(500, "error"))
                .thenReturn("recovered");

        // When
        var result = handler.execute(action);

        // Then
        assertThat(result).isEqualTo("recovered");
    }

    @Test
    void execute_exhaustsRetries_throwsLastException() throws Exception {
        // Given
        var handler = new RetryHandler(2);
        ThrowingSupplier<String> action = mock(ThrowingSupplier.class);
        when(action.get()).thenThrow(new RateLimitException(429, "always"));

        // When / Then
        assertThatThrownBy(() -> handler.execute(action))
                .isInstanceOf(RateLimitException.class);
        verify(action, times(3)).get(); // initial + 2 retries
    }

    @Test
    void execute_nonRetryableError_throwsImmediately() throws Exception {
        // Given
        var handler = new RetryHandler(2);
        ThrowingSupplier<String> action = mock(ThrowingSupplier.class);
        when(action.get()).thenThrow(new NotFoundException(404, "not found"));

        // When / Then
        assertThatThrownBy(() -> handler.execute(action))
                .isInstanceOf(NotFoundException.class);
        verify(action, times(1)).get(); // no retry
    }

    @Test
    void execute_zeroMaxRetries_throwsImmediately() throws Exception {
        // Given
        var handler = new RetryHandler(0);
        ThrowingSupplier<String> action = mock(ThrowingSupplier.class);
        when(action.get()).thenThrow(new RateLimitException(429, "rate limited"));

        // When / Then
        assertThatThrownBy(() -> handler.execute(action))
                .isInstanceOf(RateLimitException.class);
        verify(action, times(1)).get();
    }
}
