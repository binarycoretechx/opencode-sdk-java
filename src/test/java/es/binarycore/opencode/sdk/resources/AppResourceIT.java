package es.binarycore.opencode.sdk.resources;

import es.binarycore.opencode.sdk.core.exception.InternalServerException;
import org.junit.jupiter.api.Test;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.assertj.core.api.Assertions.*;

class AppResourceIT extends BaseResourceIT {

    @Test
    void providers_returnsProviders_onSuccess() {
        wireMock.stubFor(get(urlEqualTo("/config/providers"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"providers\":[{\"id\":\"openai\",\"name\":\"OpenAI\",\"source\":\"api\",\"env\":[],\"models\":{}}],\"default\":null}")));

        var result = client.app().providers();

        assertThat(result.getProviders()).hasSize(1);
        assertThat(result.getProviders().get(0).getId()).isEqualTo("openai");
    }

    @Test
    void providers_throws500_onServerError() {
        wireMock.stubFor(get(urlEqualTo("/config/providers"))
                .willReturn(aResponse().withStatus(500).withBody("error")));

        assertThatThrownBy(() -> client.app().providers())
                .isInstanceOf(InternalServerException.class);
    }
}
