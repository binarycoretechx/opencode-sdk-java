package es.binarycore.opencode.sdk.model.session;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@JsonDeserialize(builder = FilePartSource.FilePartSourceBuilder.class)
public class FilePartSource {
    String path;

    @JsonPOJOBuilder(withPrefix = "")
    public static class FilePartSourceBuilder {}
}
