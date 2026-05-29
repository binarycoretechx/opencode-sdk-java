package es.binarycore.opencode.sdk.model.tui;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@JsonDeserialize(builder = TuiAppendPromptResponse.TuiAppendPromptResponseBuilder.class)
public class TuiAppendPromptResponse {
    boolean success;

    @JsonPOJOBuilder(withPrefix = "")
    public static class TuiAppendPromptResponseBuilder {}
}
