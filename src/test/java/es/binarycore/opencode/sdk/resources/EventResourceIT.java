package es.binarycore.opencode.sdk.resources;

import org.junit.jupiter.api.Test;

import es.binarycore.opencode.sdk.model.event.EventListResponse;

import java.util.List;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.assertj.core.api.Assertions.*;

class EventResourceIT extends BaseResourceIT {

    @Test
    void list_returnsEvents_onSseStream() {
        wireMock.stubFor(get(urlEqualTo("/event"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "text/event-stream")
                        .withBody("data: {\"type\":\"session.updated\"}\n\ndata: {\"type\":\"message.created\"}\n\ndata: [DONE]\n\n")));

        List<EventListResponse> events;
        try (var stream = client.event().list()) {
            events = stream.toList();
        }

        assertThat(events).hasSize(2);
    }

    @Test
    void list_canBeClosedWithoutError() {
        wireMock.stubFor(get(urlEqualTo("/event"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "text/event-stream")
                        .withBody("data: {\"type\":\"ping\"}\n\n")));

        // When / Then — no exception on close
        assertThatNoException().isThrownBy(() -> {
            try (var stream = client.event().list()) {
                // consume first event and close
                stream.findFirst();
            }
        });
    }
}
