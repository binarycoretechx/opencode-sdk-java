package es.binarycore.opencode.sdk.resources;

import es.binarycore.opencode.sdk.ClientOptions;
import es.binarycore.opencode.sdk.core.http.HttpRequestSpec;
import es.binarycore.opencode.sdk.core.http.HttpSender;
import es.binarycore.opencode.sdk.core.json.JsonMapper;
import es.binarycore.opencode.sdk.model.find.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Provides access to the Opencode {@code /find} endpoints.
 */
@Slf4j
@RequiredArgsConstructor
public class FindResource {

    private final HttpSender httpSender;
    private final JsonMapper jsonMapper;
    private final ClientOptions options;

    /** GET /find/file?query=... */
    public List<String> files(FindFilesParams params) {
        log.debug("FindResource.files(query={})", params.getQuery());
        Map<String, String> q = new LinkedHashMap<>();
        if (params.getQuery() != null) {
            q.put("query", params.getQuery());
        }
        return httpSender.sendList(
                HttpRequestSpec.builder().method("GET").path("/find/file").queryParams(q).build(),
                String.class
        );
    }

    /** GET /find/symbol?query=... */
    public List<Symbol> symbols(FindSymbolsParams params) {
        log.debug("FindResource.symbols(query={})", params.getQuery());
        Map<String, String> q = new LinkedHashMap<>();
        if (params.getQuery() != null) {
            q.put("query", params.getQuery());
        }
        return httpSender.sendList(
                HttpRequestSpec.builder().method("GET").path("/find/symbol").queryParams(q).build(),
                Symbol.class
        );
    }

    /** GET /find?pattern=... */
    public List<String> text(FindTextParams params) {
        log.debug("FindResource.text(query={})", params.getQuery());
        Map<String, String> q = new LinkedHashMap<>();
        if (params.getQuery() != null) {
            q.put("query", params.getQuery());
        }
        if (params.getPattern() != null) {
            q.put("pattern", params.getPattern());
        }
        return httpSender.sendList(
                HttpRequestSpec.builder().method("GET").path("/find").queryParams(q).build(),
                String.class
        );
    }
}
