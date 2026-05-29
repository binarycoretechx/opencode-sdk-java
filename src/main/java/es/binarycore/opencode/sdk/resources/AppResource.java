package es.binarycore.opencode.sdk.resources;

import es.binarycore.opencode.sdk.ClientOptions;
import es.binarycore.opencode.sdk.core.http.HttpRequestSpec;
import es.binarycore.opencode.sdk.core.http.HttpSender;
import es.binarycore.opencode.sdk.core.json.JsonMapper;
import es.binarycore.opencode.sdk.model.app.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Provides access to app-level Opencode endpoints.
 *
 * <p>Note: the Opencode server does not expose a {@code /app} REST endpoint.
 * Provider information is available via {@code /config/providers}.
 */
@Slf4j
@RequiredArgsConstructor
public class AppResource {

    private final HttpSender httpSender;
    private final JsonMapper jsonMapper;
    private final ClientOptions options;

    /**
     * GET /config/providers — returns the list of configured AI providers.
     *
     * <p>Previously documented as {@code GET /app/providers}; the actual API path is
     * {@code /config/providers}.
     */
    public AppProvidersResponse providers() {
        log.debug("AppResource.providers()");
        return httpSender.send(
                HttpRequestSpec.builder().method("GET").path("/config/providers").build(),
                AppProvidersResponse.class
        );
    }
}
