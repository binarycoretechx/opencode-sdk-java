package es.binarycore.opencode.sdk.core.sse;

import es.binarycore.opencode.sdk.core.json.JsonMapper;
import lombok.extern.slf4j.Slf4j;

import java.util.Objects;
import java.util.stream.Stream;

/**
 * Parses a raw line stream in {@code text/event-stream} format into a typed object stream.
 *
 * <p>Expected SSE format:
 * <pre>
 *   data: {"field": "value"}
 *
 *   data: {"field": "value2"}
 * </pre>
 *
 * <p>Lines that are not {@code data:} prefixed, empty {@code data:} lines, and
 * {@code [DONE]} sentinels are silently skipped. Malformed JSON events are logged
 * as warnings and skipped — the stream is never interrupted.
 *
 * <p>The returned stream is lazy: it consumes lines only as the caller iterates.
 * The caller must close the stream (e.g. with try-with-resources) to release the connection.
 */
@Slf4j
public class SseReader {

    private SseReader() {
    }

    /**
     * Parses an SSE line stream into a typed object stream.
     *
     * @param lines     raw line stream from the HTTP response body
     * @param eventType target deserialization class
     * @param mapper    {@link JsonMapper} instance for JSON parsing
     * @param <T>       the event type
     * @return lazy stream of deserialized event objects
     */
    public static <T> Stream<T> parse(Stream<String> lines, Class<T> eventType, JsonMapper mapper) {
        return lines
                .filter(line -> line.startsWith("data:"))
                .map(line -> line.substring("data:".length()).strip())
                .filter(data -> !data.isEmpty() && !data.equals("[DONE]"))
                .map(data -> deserializeSafely(data, eventType, mapper))
                .filter(Objects::nonNull);
    }

    private static <T> T deserializeSafely(String data, Class<T> eventType, JsonMapper mapper) {
        try {
            return mapper.deserialize(data, eventType);
        } catch (Exception ex) {
            log.warn("SSE: failed to deserialize event — skipping. data={}", data, ex);
            return null;
        }
    }
}
