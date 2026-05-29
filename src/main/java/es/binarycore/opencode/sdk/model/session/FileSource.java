package es.binarycore.opencode.sdk.model.session;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@JsonDeserialize(builder = FileSource.FileSourceBuilder.class)
public class FileSource {
    String path;
    Integer start;
    Integer end;

    @JsonPOJOBuilder(withPrefix = "")
    public static class FileSourceBuilder {}
}
