package es.binarycore.opencode.sdk.model.file;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@JsonDeserialize(builder = FileReadResponse.FileReadResponseBuilder.class)
public class FileReadResponse {
    /** MIME type of the file (e.g. {@code "text"}). */
    String type;
    String content;

    @JsonPOJOBuilder(withPrefix = "")
    public static class FileReadResponseBuilder {}
}
