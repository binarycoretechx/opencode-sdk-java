package es.binarycore.opencode.sdk;

import es.binarycore.opencode.sdk.core.http.ErrorHandler;
import es.binarycore.opencode.sdk.core.http.JdkHttpSender;
import es.binarycore.opencode.sdk.core.http.RetryHandler;
import es.binarycore.opencode.sdk.core.json.JsonMapper;
import es.binarycore.opencode.sdk.resources.*;
import lombok.extern.slf4j.Slf4j;

/**
 * Main entry point for the Opencode Java SDK.
 *
 * <p>Create an instance with default options:
 * <pre>{@code
 * var client = OpencodeClient.create();
 * }</pre>
 *
 * <p>Or with custom configuration:
 * <pre>{@code
 * var client = OpencodeClient.create(
 *     ClientOptions.builder()
 *         .baseUrl("http://localhost:9000")
 *         .timeout(Duration.ofSeconds(30))
 *         .maxRetries(3)
 *         .build()
 * );
 * }</pre>
 *
 * <p>Thread-safety: this class is immutable after construction and safe for concurrent use.
 */
@Slf4j
public final class OpencodeClient {

    private final EventResource event;
    private final AppResource app;
    private final FindResource find;
    private final FileResource file;
    private final ConfigResource config;
    private final SessionResource session;
    private final TuiResource tui;

    private OpencodeClient(ClientOptions options) {
        log.debug("OpencodeClient init — baseUrl={}", options.getBaseUrl());
        var jsonMapper = new JsonMapper();
        var retryHandler = new RetryHandler(options.getMaxRetries());
        var errorHandler = new ErrorHandler();
        var httpSender = new JdkHttpSender(options, retryHandler, errorHandler, jsonMapper);

        this.event   = new EventResource(httpSender, jsonMapper, options);
        this.app     = new AppResource(httpSender, jsonMapper, options);
        this.find    = new FindResource(httpSender, jsonMapper, options);
        this.file    = new FileResource(httpSender, jsonMapper, options);
        this.config  = new ConfigResource(httpSender, jsonMapper, options);
        this.session = new SessionResource(httpSender, jsonMapper, options);
        this.tui     = new TuiResource(httpSender, jsonMapper, options);
    }

    /**
     * Creates a client with default {@link ClientOptions}
     * (baseUrl: {@code http://localhost:9000}, timeout: 60s, maxRetries: 2).
     */
    public static OpencodeClient create() {
        return new OpencodeClient(ClientOptions.builder().build());
    }

    /**
     * Creates a client with the given options.
     *
     * @param options client configuration
     */
    public static OpencodeClient create(ClientOptions options) {
        return new OpencodeClient(options);
    }

    /** Access to {@code /event} SSE streaming endpoint. */
    public EventResource event() {
        return event;
    }

    /** Access to {@code /app} endpoints. */
    public AppResource app() {
        return app;
    }

    /** Access to {@code /find} endpoints. */
    public FindResource find() {
        return find;
    }

    /** Access to {@code /file} endpoints. */
    public FileResource file() {
        return file;
    }

    /** Access to {@code /config} endpoint. */
    public ConfigResource config() {
        return config;
    }

    /** Access to {@code /session} endpoints. */
    public SessionResource session() {
        return session;
    }

    /** Access to {@code /tui} endpoints. */
    public TuiResource tui() {
        return tui;
    }
}
