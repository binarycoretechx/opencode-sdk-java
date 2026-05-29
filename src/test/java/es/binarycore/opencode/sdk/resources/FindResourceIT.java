package es.binarycore.opencode.sdk.resources;

import es.binarycore.opencode.sdk.model.find.FindFilesParams;
import es.binarycore.opencode.sdk.model.find.FindSymbolsParams;
import es.binarycore.opencode.sdk.model.find.FindTextParams;
import org.junit.jupiter.api.Test;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.assertj.core.api.Assertions.*;

class FindResourceIT extends BaseResourceIT {

    @Test
    void files_returnsFiles_onSuccess() {
        wireMock.stubFor(get(urlPathEqualTo("/find/file"))
                .withQueryParam("query", equalTo("Main"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("[\"Main.java\",\"MainTest.java\"]")));

        var result = client.find().files(FindFilesParams.builder().query("Main").build());

        assertThat(result).containsExactly("Main.java", "MainTest.java");
    }

    @Test
    void symbols_returnsSymbols_onSuccess() {
        wireMock.stubFor(get(urlPathEqualTo("/find/symbol"))
                .withQueryParam("query", equalTo("Opencode"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("[{\"name\":\"OpencodeClient\",\"kind\":\"class\"}]")));

        var result = client.find().symbols(FindSymbolsParams.builder().query("Opencode").build());

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("OpencodeClient");
    }

    @Test
    void text_returnsResults_onSuccess() {
        wireMock.stubFor(get(urlPathEqualTo("/find"))
                .withQueryParam("query", equalTo("hello"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("[\"match1\"]")));

        var result = client.find().text(FindTextParams.builder().query("hello").build());

        assertThat(result).containsExactly("match1");
    }
}
