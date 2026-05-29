package es.binarycore.opencode.sdk.resources;

import es.binarycore.opencode.sdk.model.tui.TuiAppendPromptParams;
import es.binarycore.opencode.sdk.model.tui.TuiAppendPromptResponse;
import es.binarycore.opencode.sdk.model.tui.TuiOpenHelpResponse;
import es.binarycore.opencode.sdk.core.exception.InternalServerException;
import org.junit.jupiter.api.Test;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.assertj.core.api.Assertions.*;

class TuiResourceIT extends BaseResourceIT {

    @Test
    void appendPrompt_returnsSuccess_onValidRequest() {
        wireMock.stubFor(post(urlEqualTo("/tui/append-prompt"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"success\":true}")));

        TuiAppendPromptParams params = TuiAppendPromptParams.builder().text("Hello AI").build();
        TuiAppendPromptResponse response = client.tui().appendPrompt(params);

        assertThat(response.isSuccess()).isTrue();
    }

    @Test
    void openHelp_returnsSuccess_onValidRequest() {
        wireMock.stubFor(post(urlEqualTo("/tui/open-help"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"success\":true}")));

        TuiOpenHelpResponse response = client.tui().openHelp();

        assertThat(response.isSuccess()).isTrue();
    }

    @Test
    void appendPrompt_throwsInternalServerException_on500() {
        wireMock.stubFor(post(urlEqualTo("/tui/append-prompt"))
                .willReturn(aResponse()
                        .withStatus(500)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"error\":\"internal error\"}")));

        TuiAppendPromptParams params = TuiAppendPromptParams.builder().text("crash").build();

        assertThatThrownBy(() -> client.tui().appendPrompt(params))
                .isInstanceOf(InternalServerException.class);
    }
}
