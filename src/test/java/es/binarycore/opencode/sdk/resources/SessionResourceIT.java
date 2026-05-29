package es.binarycore.opencode.sdk.resources;

import es.binarycore.opencode.sdk.core.exception.NotFoundException;
import org.junit.jupiter.api.Test;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.assertj.core.api.Assertions.*;

class SessionResourceIT extends BaseResourceIT {

    @Test
    void create_returnsSession_onSuccess() {
        wireMock.stubFor(post(urlEqualTo("/session"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"id\":\"sess-1\",\"title\":\"Test Session\"}")));

        var session = client.session().create();

        assertThat(session.getId()).isEqualTo("sess-1");
        assertThat(session.getTitle()).isEqualTo("Test Session");
    }

    @Test
    void create_throwsNotFoundException_on404() {
        wireMock.stubFor(post(urlEqualTo("/session"))
                .willReturn(aResponse().withStatus(404).withBody("{}")));

        assertThatThrownBy(() -> client.session().create())
                .isInstanceOf(NotFoundException.class)
                .extracting(ex -> ((NotFoundException) ex).getStatusCode())
                .isEqualTo(404);
    }

    @Test
    void list_returnsSessions_onSuccess() {
        wireMock.stubFor(get(urlEqualTo("/session"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("[{\"id\":\"s1\"},{\"id\":\"s2\"}]")));

        var sessions = client.session().list();

        assertThat(sessions).hasSize(2);
        assertThat(sessions.get(0).getId()).isEqualTo("s1");
    }

    @Test
    void delete_returnSuccess_onSuccess() {
        wireMock.stubFor(delete(urlEqualTo("/session/sess-1"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("true")));

        var result = client.session().delete("sess-1");

        assertThat(result).isTrue();
    }

    @Test
    void abort_returnsSuccess_onSuccess() {
        wireMock.stubFor(post(urlEqualTo("/session/sess-1/abort"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"success\":true}")));

        var result = client.session().abort("sess-1");

        assertThat(result.isSuccess()).isTrue();
    }

    @Test
    void messages_returnsMessages_onSuccess() {
        wireMock.stubFor(get(urlEqualTo("/session/sess-1/message"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("[{\"id\":\"msg-1\",\"role\":\"user\"}]")));

        var result = client.session().messages("sess-1");

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getRole()).isEqualTo("user");
    }
}
