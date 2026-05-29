package es.binarycore.opencode.sdk.resources;

import es.binarycore.opencode.sdk.ClientOptions;
import es.binarycore.opencode.sdk.core.http.HttpRequestSpec;
import es.binarycore.opencode.sdk.core.http.HttpSender;
import es.binarycore.opencode.sdk.core.json.JsonMapper;
import es.binarycore.opencode.sdk.model.config.Config;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Provides access to the Opencode {@code /config} endpoint.
 */
@Slf4j
@RequiredArgsConstructor
public class ConfigResource {

    private final HttpSender httpSender;
    private final JsonMapper jsonMapper;
    private final ClientOptions options;

    /**
     * Retrieves the current Opencode configuration.
     * GET /config
     *
     * @return the current {@link Config}
     */
    public Config get() {
        log.debug("ConfigResource.get()");
        return httpSender.send(
                HttpRequestSpec.builder().method("GET").path("/config").build(),
                Config.class
        );
    }
}
