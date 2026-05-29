package es.binarycore.opencode.sdk.resources;

import es.binarycore.opencode.sdk.ClientOptions;
import es.binarycore.opencode.sdk.core.http.HttpRequestSpec;
import es.binarycore.opencode.sdk.core.http.HttpSender;
import es.binarycore.opencode.sdk.core.json.JsonMapper;
import es.binarycore.opencode.sdk.model.tui.TuiAppendPromptParams;
import es.binarycore.opencode.sdk.model.tui.TuiAppendPromptResponse;
import es.binarycore.opencode.sdk.model.tui.TuiOpenHelpResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Provides access to the Opencode {@code /tui} endpoints.
 */
@Slf4j
@RequiredArgsConstructor
public class TuiResource {

    private final HttpSender httpSender;
    private final JsonMapper jsonMapper;
    private final ClientOptions options;

    /** POST /tui/append-prompt */
    public TuiAppendPromptResponse appendPrompt(TuiAppendPromptParams params) {
        log.debug("TuiResource.appendPrompt()");
        return httpSender.send(
                HttpRequestSpec.builder().method("POST").path("/tui/append-prompt").body(params).build(),
                TuiAppendPromptResponse.class
        );
    }

    /** POST /tui/open-help */
    public TuiOpenHelpResponse openHelp() {
        log.debug("TuiResource.openHelp()");
        return httpSender.send(
                HttpRequestSpec.builder().method("POST").path("/tui/open-help").build(),
                TuiOpenHelpResponse.class
        );
    }
}
