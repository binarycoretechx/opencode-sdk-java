package es.binarycore.opencode.sdk.resources;

import es.binarycore.opencode.sdk.ClientOptions;
import es.binarycore.opencode.sdk.core.http.HttpRequestSpec;
import es.binarycore.opencode.sdk.core.http.HttpSender;
import es.binarycore.opencode.sdk.core.json.JsonMapper;
import es.binarycore.opencode.sdk.model.file.File;
import es.binarycore.opencode.sdk.model.file.FileReadParams;
import es.binarycore.opencode.sdk.model.file.FileReadResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Map;

/**
 * Provides access to the Opencode {@code /file} endpoints.
 */
@Slf4j
@RequiredArgsConstructor
public class FileResource {

    private final HttpSender httpSender;
    private final JsonMapper jsonMapper;
    private final ClientOptions options;

    /** GET /file/content?path=... */
    public FileReadResponse read(FileReadParams params) {
        log.debug("FileResource.read(path={})", params.getPath());
        return httpSender.send(
                HttpRequestSpec.builder()
                        .method("GET")
                        .path("/file/content")
                        .queryParams(params.getPath() != null ? Map.of("path", params.getPath()) : Map.of())
                        .build(),
                FileReadResponse.class
        );
    }

    /** GET /file/status */
    public List<File> status() {
        log.debug("FileResource.status()");
        return httpSender.sendList(
                HttpRequestSpec.builder().method("GET").path("/file/status").build(),
                File.class
        );
    }
}
