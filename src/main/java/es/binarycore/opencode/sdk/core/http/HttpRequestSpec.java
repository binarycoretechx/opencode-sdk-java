package es.binarycore.opencode.sdk.core.http;

import lombok.Builder;
import lombok.Value;

import java.util.Map;

/**
 * Immutable specification of an HTTP request to be executed by {@link HttpSender}.
 */
@Value
@Builder
public class HttpRequestSpec {

    /** HTTP method: GET, POST, DELETE, etc. */
    String method;

    /** Request path, e.g. {@code /session/{id}/chat}. Must start with {@code /}. */
    String path;

    /** Query parameters appended to the URL for GET requests. May be null or empty. */
    Map<String, String> queryParams;

    /** Request body object. Serialized to JSON if not null. Ignored for GET. */
    Object body;

    /** Additional per-request headers. Merged with {@code ClientOptions.defaultHeaders}. */
    Map<String, String> headers;
}
