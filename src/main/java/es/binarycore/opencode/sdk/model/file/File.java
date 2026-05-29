package es.binarycore.opencode.sdk.model.file;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@JsonDeserialize(builder = File.FileBuilder.class)
public class File {
    String path;
    String content;
    Long size;

    @JsonPOJOBuilder(withPrefix = "")
    public static class FileBuilder {}
}
