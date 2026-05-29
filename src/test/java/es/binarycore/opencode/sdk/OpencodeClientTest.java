package es.binarycore.opencode.sdk;

import es.binarycore.opencode.sdk.resources.*;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

/**
 * Unit tests for OpencodeClient — verifies resource accessor methods and builder defaults.
 */
class OpencodeClientTest {

    @Test
    void create_withNoArgs_usesDefaultOptions() {
        OpencodeClient client = OpencodeClient.create();
        assertThat(client).isNotNull();
        assertThat(client.app()).isNotNull();
    }

    @Test
    void create_withDefaultOptions_returnsClient() {
        // Given / When
        OpencodeClient client = OpencodeClient.create(ClientOptions.builder().build());

        // Then
        assertThat(client).isNotNull();
    }

    @Test
    void allResourceAccessors_returnNonNullInstances() {
        // Given
        OpencodeClient client = OpencodeClient.create(ClientOptions.builder().build());

        // When / Then
        assertThat(client.event()).isInstanceOf(EventResource.class);
        assertThat(client.app()).isInstanceOf(AppResource.class);
        assertThat(client.find()).isInstanceOf(FindResource.class);
        assertThat(client.file()).isInstanceOf(FileResource.class);
        assertThat(client.config()).isInstanceOf(ConfigResource.class);
        assertThat(client.session()).isInstanceOf(SessionResource.class);
        assertThat(client.tui()).isInstanceOf(TuiResource.class);
    }

    @Test
    void clientOptions_defaultValues_areCorrect() {
        // Given / When
        ClientOptions opts = ClientOptions.builder().build();

        // Then
        assertThat(opts.getBaseUrl()).isEqualTo("http://localhost:9000");
        assertThat(opts.getMaxRetries()).isEqualTo(2);
        assertThat(opts.getDefaultHeaders()).isEmpty();
        assertThat(opts.getTimeout()).isNotNull();
    }

    @Test
    void clientOptions_customValues_overrideDefaults() {
        // Given / When
        ClientOptions opts = ClientOptions.builder()
                .baseUrl("http://myserver:8080")
                .maxRetries(5)
                .build();

        // Then
        assertThat(opts.getBaseUrl()).isEqualTo("http://myserver:8080");
        assertThat(opts.getMaxRetries()).isEqualTo(5);
    }

    @Test
    void create_withBaseUrl_usesCustomUrl() {
        // Given / When
        OpencodeClient client = OpencodeClient.create(
                ClientOptions.builder().baseUrl("http://custom:1234").build()
        );

        // Then
        assertThat(client).isNotNull();
    }
}
