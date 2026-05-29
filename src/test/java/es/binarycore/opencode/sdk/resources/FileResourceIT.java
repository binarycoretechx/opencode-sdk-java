package es.binarycore.opencode.sdk.resources;

import es.binarycore.opencode.sdk.model.file.FileReadParams;
import es.binarycore.opencode.sdk.model.file.FileReadResponse;
import es.binarycore.opencode.sdk.core.exception.NotFoundException;
import org.junit.jupiter.api.Test;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.assertj.core.api.Assertions.*;

class FileResourceIT extends BaseResourceIT {

    @Test
    void read_returnsContent_onSuccess() {
        wireMock.stubFor(get(urlPathEqualTo("/file/content"))
                .withQueryParam("path", equalTo("/src/Main.java"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"content\":\"public class Main {}\"}")));

        FileReadParams params = FileReadParams.builder().path("/src/Main.java").build();
        FileReadResponse response = client.file().read(params);

        assertThat(response.getContent()).isEqualTo("public class Main {}");
    }

    @Test
    void status_returnsFileList_onSuccess() {
        wireMock.stubFor(get(urlEqualTo("/file/status"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("[]")));

        var response = client.file().status();

        assertThat(response).isNotNull();
        assertThat(response).isEmpty();
    }

    @Test
    void read_throwsNotFoundException_on404() {
        wireMock.stubFor(get(urlPathEqualTo("/file/content"))
                .willReturn(aResponse()
                        .withStatus(404)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"error\":\"file not found\"}")));

        FileReadParams params = FileReadParams.builder().path("/missing.java").build();

        assertThatThrownBy(() -> client.file().read(params))
                .isInstanceOf(NotFoundException.class);
    }
}
