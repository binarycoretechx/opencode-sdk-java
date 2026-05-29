package es.binarycore.opencode.sdk.model.find;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;
import java.util.List;

@Value
@Builder
@JsonDeserialize(builder = FindTextResponse.FindTextResponseBuilder.class)
public class FindTextResponse {
    List<String> results;

    @JsonPOJOBuilder(withPrefix = "")
    public static class FindTextResponseBuilder {}
}
