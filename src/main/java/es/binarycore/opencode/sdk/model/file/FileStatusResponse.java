package es.binarycore.opencode.sdk.model.file;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;
import java.util.List;

@Value
@Builder
@JsonDeserialize(builder = FileStatusResponse.FileStatusResponseBuilder.class)
public class FileStatusResponse {
    List<File> files;

    @JsonPOJOBuilder(withPrefix = "")
    public static class FileStatusResponseBuilder {}
}
