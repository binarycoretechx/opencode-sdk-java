package es.binarycore.opencode.sdk.core.http;

import es.binarycore.opencode.sdk.core.exception.OpencodeApiException;

import java.util.List;
import java.util.stream.Stream;

/**
 * Abstraction over HTTP transport used by all {@code *Resource} classes.
 * Implementations handle connection lifecycle, timeouts, and header injection.
 */
public interface HttpSender {

    /**
     * Executes a synchronous HTTP request and returns the deserialized response body.
     *
     * @param spec         the request specification
     * @param responseType the expected response class
     * @param <T>          the response type
     * @return deserialized response
     * @throws OpencodeApiException if the server returns an error or no connection can be established
     */
    <T> T send(HttpRequestSpec spec, Class<T> responseType);

    /**
     * Executes a synchronous HTTP request and returns the deserialized response body as a list.
     * Use this when the API returns a JSON array at the top level.
     *
     * @param spec        the request specification
     * @param elementType the list element class
     * @param <T>         the element type
     * @return deserialized list
     * @throws OpencodeApiException if the server returns an error or no connection can be established
     */
    <T> List<T> sendList(HttpRequestSpec spec, Class<T> elementType);

    /**
     * Opens an SSE (Server-Sent Events) stream and returns a lazy {@link Stream} of deserialized events.
     * The caller is responsible for closing the stream to release the connection.
     *
     * @param spec      the request specification (typically GET)
     * @param eventType the expected event class
     * @param <T>       the event type
     * @return lazy stream of events
     * @throws OpencodeApiException if the connection cannot be established
     */
    <T> Stream<T> stream(HttpRequestSpec spec, Class<T> eventType);
}
