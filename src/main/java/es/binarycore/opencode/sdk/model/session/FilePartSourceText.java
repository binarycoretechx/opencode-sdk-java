package es.binarycore.opencode.sdk.model.session;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@JsonDeserialize(builder = FilePartSourceText.FilePartSourceTextBuilder.class)
public class FilePartSourceText {
    String path;
    String text;

    @JsonPOJOBuilder(withPrefix = "")
    public static class FilePartSourceTextBuilder {}
}
