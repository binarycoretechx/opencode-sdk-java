package es.binarycore.opencode.sdk.model.find;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;
import java.util.List;

@Value
@Builder
@JsonDeserialize(builder = FindFilesResponse.FindFilesResponseBuilder.class)
public class FindFilesResponse {
    List<String> files;

    @JsonPOJOBuilder(withPrefix = "")
    public static class FindFilesResponseBuilder {}
}
