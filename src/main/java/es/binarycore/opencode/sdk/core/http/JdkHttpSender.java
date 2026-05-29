package es.binarycore.opencode.sdk.core.http;

import es.binarycore.opencode.sdk.ClientOptions;
import es.binarycore.opencode.sdk.core.exception.ApiConnectionException;
import es.binarycore.opencode.sdk.core.json.JsonMapper;
import es.binarycore.opencode.sdk.core.sse.SseReader;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * {@link HttpSender} implementation backed by {@link java.net.http.HttpClient} (JDK 17).
 *
 * <p>Features:
 * <ul>
 *   <li>Applies per-request timeout from {@link ClientOptions}</li>
 *   <li>Injects default headers from {@link ClientOptions}</li>
 *   <li>Serializes non-null request bodies to JSON</li>
 *   <li>Appends query parameters to the URI for all methods</li>
 *   <li>Delegates retries to {@link RetryHandler}</li>
 *   <li>Delegates error mapping to {@link ErrorHandler}</li>
 * </ul>
 */
@Slf4j
public class JdkHttpSender implements HttpSender {

    private final ClientOptions options;
    private final RetryHandler retryHandler;
    private final ErrorHandler errorHandler;
    private final HttpClient httpClient;
    private final JsonMapper jsonMapper;

    public JdkHttpSender(ClientOptions options, RetryHandler retryHandler,
                         ErrorHandler errorHandler, JsonMapper jsonMapper) {
        this.options = options;
        this.retryHandler = retryHandler;
        this.errorHandler = errorHandler;
        this.jsonMapper = jsonMapper;
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(options.getTimeout())
                .version(HttpClient.Version.HTTP_1_1)
                .build();
    }

    @Override
    public <T> T send(HttpRequestSpec spec, Class<T> responseType) {
        return retryHandler.execute(() -> {
            var request = buildRequest(spec, options.getTimeout());
            log.debug("HTTP {} {}", spec.getMethod(), request.uri());
            HttpResponse<String> response;
            try {
                response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            } catch (IOException | InterruptedException ex) {
                if (ex instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                throw new ApiConnectionException("HTTP connection error: " + ex.getMessage(), ex);
            }
            log.debug("HTTP {} → {}", request.uri(), response.statusCode());
            errorHandler.check(response);
            return jsonMapper.deserialize(response.body(), responseType);
        });
    }

    @Override
    public <T> List<T> sendList(HttpRequestSpec spec, Class<T> elementType) {
        return retryHandler.execute(() -> {
            var request = buildRequest(spec, options.getTimeout());
            log.debug("HTTP {} {}", spec.getMethod(), request.uri());
            HttpResponse<String> response;
            try {
                response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            } catch (IOException | InterruptedException ex) {
                if (ex instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                throw new ApiConnectionException("HTTP connection error: " + ex.getMessage(), ex);
            }
            log.debug("HTTP {} → {}", request.uri(), response.statusCode());
            errorHandler.check(response);
            return jsonMapper.deserializeList(response.body(), elementType);
        });
    }

    @Override
    public <T> Stream<T> stream(HttpRequestSpec spec, Class<T> eventType) {
        var request = buildRequest(spec, null); // no timeout for SSE streams
        log.debug("SSE {} {}", spec.getMethod(), request.uri());
        HttpResponse<Stream<String>> response;
        try {
            response = httpClient.send(request, HttpResponse.BodyHandlers.ofLines());
        } catch (IOException | InterruptedException ex) {
            if (ex instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            throw new ApiConnectionException("SSE connection error: " + ex.getMessage(), ex);
        }
        log.debug("SSE {} → {}", request.uri(), response.statusCode());
        // Check for HTTP error on the SSE response headers (status only — no body yet)
        if (response.statusCode() >= 400) {
            throw new ApiConnectionException("SSE endpoint returned error status: " + response.statusCode());
        }
        return SseReader.parse(response.body(), eventType, jsonMapper);
    }

    private HttpRequest buildRequest(HttpRequestSpec spec, Duration timeout) {
        var uri = buildUri(spec);
        var builder = HttpRequest.newBuilder()
                .uri(uri);
        if (timeout != null) {
            builder.timeout(timeout);
        }

        // Apply default headers
        options.getDefaultHeaders().forEach(builder::header);

        // Apply per-request headers
        if (spec.getHeaders() != null) {
            spec.getHeaders().forEach(builder::header);
        }

        // Set method and body
        String method = spec.getMethod().toUpperCase();
        HttpRequest.BodyPublisher bodyPublisher = buildBody(spec);

        builder.method(method, bodyPublisher);
        if ("POST".equals(method) || "PUT".equals(method)) {
            builder.header("Content-Type", "application/json");
        }

        return builder.build();
    }

    private HttpRequest.BodyPublisher buildBody(HttpRequestSpec spec) {
        if (spec.getBody() == null) {
            if ("POST".equalsIgnoreCase(spec.getMethod()) || "PUT".equalsIgnoreCase(spec.getMethod())) {
                return HttpRequest.BodyPublishers.ofString("{}");
            }
            return HttpRequest.BodyPublishers.noBody();
        }
        String json = jsonMapper.serialize(spec.getBody());
        return HttpRequest.BodyPublishers.ofString(json);
    }

    private URI buildUri(HttpRequestSpec spec) {
        String url = options.getBaseUrl() + spec.getPath();
        Map<String, String> params = spec.getQueryParams();
        if (params != null && !params.isEmpty()) {
            String query = params.entrySet().stream()
                    .map(e -> encode(e.getKey()) + "=" + encode(e.getValue()))
                    .collect(Collectors.joining("&"));
            url = url + "?" + query;
        }
        try {
            return new URI(url);
        } catch (URISyntaxException ex) {
            throw new ApiConnectionException("Invalid URI: " + url, ex);
        }
    }

    private String encode(String value) {
        return java.net.URLEncoder.encode(value, java.nio.charset.StandardCharsets.UTF_8);
    }
}
