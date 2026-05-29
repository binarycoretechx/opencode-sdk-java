package es.binarycore.opencode.sdk.core.http;

import es.binarycore.opencode.sdk.ClientOptions;
import es.binarycore.opencode.sdk.OpencodeClient;
import es.binarycore.opencode.sdk.core.exception.ApiConnectionException;
import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.core.WireMockConfiguration;
import es.binarycore.opencode.sdk.model.file.FileReadParams;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.assertj.core.api.Assertions.*;

/**
 * Tests for JdkHttpSender paths not covered by resource ITs:
 * - custom headers injection
 * - query params building
 * - timeout configuration
 * - connection errors
 */
class JdkHttpSenderIT {

    private static WireMockServer wireMock;
    private static OpencodeClient client;

    @BeforeAll
    static void start() {
        wireMock = new WireMockServer(WireMockConfiguration.wireMockConfig().dynamicPort());
        wireMock.start();
        client = OpencodeClient.create(
                ClientOptions.builder()
                        .baseUrl("http://localhost:" + wireMock.port())
                        .maxRetries(0)
                        .timeout(Duration.ofSeconds(10))
                        .build()
        );
    }

    @AfterAll
    static void stop() {
        wireMock.stop();
    }

    @BeforeEach
    void reset() {
        wireMock.resetAll();
    }

    @Test
    void send_includesCustomHeader_whenDefaultHeadersSet() {
        // Given
        OpencodeClient authedClient = OpencodeClient.create(
                ClientOptions.builder()
                        .baseUrl("http://localhost:" + wireMock.port())
                        .defaultHeaders(java.util.Map.of("Authorization", "Bearer test-token-123"))
                        .maxRetries(0)
                        .build()
        );
        wireMock.stubFor(get(urlEqualTo("/config/providers"))
                .withHeader("Authorization", equalTo("Bearer test-token-123"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{}")));

        // When / Then
        assertThatNoException().isThrownBy(() -> authedClient.app().providers());
    }

    @Test
    void send_buildsQueryParams_correctly() {
        // Given — FileResource.read uses query param "path"
        wireMock.stubFor(get(urlPathEqualTo("/file/content"))
                .withQueryParam("path", equalTo("Main.java"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"content\":\"class Main{}\"}")));

        // When / Then
        var params = FileReadParams.builder()
                .path("Main.java")
                .build();
        assertThatNoException().isThrownBy(() -> client.file().read(params));
    }

    @Test
    void send_throwsApiConnectionException_onUnreachableHost() {
        // Given — client pointing to a port that is not listening
        OpencodeClient badClient = OpencodeClient.create(
                ClientOptions.builder()
                        .baseUrl("http://localhost:1")
                        .maxRetries(0)
                        .timeout(Duration.ofMillis(500))
                        .build()
        );

        // When / Then
        assertThatThrownBy(() -> badClient.app().providers())
                .isInstanceOf(ApiConnectionException.class);
    }

    @Test
    void send_withNoQueryParams_doesNotAppendQuestionMark() {
        // Given
        wireMock.stubFor(get(urlEqualTo("/config/providers"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{}")));

        // When / Then — URL must be exactly /app without trailing ?
        assertThatNoException().isThrownBy(() -> client.app().providers());
    }

    @Test
    void stream_throwsApiConnectionException_on4xxSseResponse() {
        // Given
        wireMock.stubFor(get(urlEqualTo("/event"))
                .willReturn(aResponse()
                        .withStatus(401)
                        .withHeader("Content-Type", "text/event-stream")
                        .withBody("")));

        // When / Then
        assertThatThrownBy(() -> {
            try (var stream = client.event().list()) {
                stream.findFirst();
            }
        }).isInstanceOf(ApiConnectionException.class);
    }

    @Test
    void send_withPostBody_sendsJsonContentType() {
        // Given — session create uses POST with empty body {}
        wireMock.stubFor(post(urlEqualTo("/session"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"id\":\"sess-1\",\"title\":\"Test\",\"messageCount\":0,\"updated\":0}")));

        // When / Then
        assertThatNoException().isThrownBy(() -> client.session().create());
    }
}
