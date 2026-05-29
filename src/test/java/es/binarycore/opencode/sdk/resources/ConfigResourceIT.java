package es.binarycore.opencode.sdk.resources;

import es.binarycore.opencode.sdk.core.exception.NotFoundException;
import org.junit.jupiter.api.Test;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.assertj.core.api.Assertions.*;

class ConfigResourceIT extends BaseResourceIT {

    @Test
    void get_returnsConfig_onSuccess() {
        wireMock.stubFor(get(urlEqualTo("/config"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"model\":\"gpt-4\"}")));

        var config = client.config().get();

        assertThat(config.getModel()).isEqualTo("gpt-4");
    }

    @Test
    void get_throwsNotFoundException_on404() {
        wireMock.stubFor(get(urlEqualTo("/config"))
                .willReturn(aResponse().withStatus(404).withBody("{}")));

        assertThatThrownBy(() -> client.config().get())
                .isInstanceOf(NotFoundException.class);
    }
}
