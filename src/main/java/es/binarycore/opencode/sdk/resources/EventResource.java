package es.binarycore.opencode.sdk.resources;

import es.binarycore.opencode.sdk.ClientOptions;
import es.binarycore.opencode.sdk.core.http.HttpRequestSpec;
import es.binarycore.opencode.sdk.core.http.HttpSender;
import es.binarycore.opencode.sdk.core.json.JsonMapper;
import es.binarycore.opencode.sdk.model.event.EventListResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.stream.Stream;

/**
 * Provides access to the Opencode {@code /event} SSE endpoint.
 *
 * <p>The returned stream is lazy and must be closed by the caller to release the connection:
 * <pre>{@code
 *   try (var events = client.event().list()) {
 *       events.forEach(e -> System.out.println(e.getType()));
 *   }
 * }</pre>
 */
@Slf4j
@RequiredArgsConstructor
public class EventResource {

    private final HttpSender httpSender;
    private final JsonMapper jsonMapper;
    private final ClientOptions options;

    /**
     * Opens a Server-Sent Events stream from the Opencode event endpoint.
     * GET /event (Content-Type: text/event-stream)
     *
     * @return lazy stream of {@link EventListResponse} events; caller must close the stream
     */
    public Stream<EventListResponse> list() {
        log.debug("EventResource.list() — opening SSE stream");
        return httpSender.stream(
                HttpRequestSpec.builder().method("GET").path("/event").build(),
                EventListResponse.class
        );
    }
}
