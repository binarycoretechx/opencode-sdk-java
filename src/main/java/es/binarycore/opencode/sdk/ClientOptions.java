package es.binarycore.opencode.sdk;

import lombok.Builder;
import lombok.Value;

import java.time.Duration;
import java.util.Map;

/**
 * Configuration options for {@link OpencodeClient}.
 * All fields have sensible defaults and can be overridden via the builder.
 */
@Value
@Builder
public class ClientOptions {

    /** Base URL of the Opencode server. Defaults to the local server address. */
    @Builder.Default
    String baseUrl = "http://localhost:9000";

    /** Request timeout applied to every HTTP call. Default: 60 seconds. */
    @Builder.Default
    Duration timeout = Duration.ofSeconds(60);

    /**
     * Maximum number of automatic retries on transient errors
     * (408, 409, 429, 5xx, connection errors). Default: 2.
     */
    @Builder.Default
    int maxRetries = 2;

    /** Additional HTTP headers sent with every request. Default: empty. */
    @Builder.Default
    Map<String, String> defaultHeaders = Map.of();
}
