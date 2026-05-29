package es.binarycore.opencode.sdk.model.session;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@JsonDeserialize(builder = ToolStateCompleted.ToolStateCompletedBuilder.class)
public class ToolStateCompleted implements ToolState {
    String state;

    @JsonPOJOBuilder(withPrefix = "")
    public static class ToolStateCompletedBuilder {}
}
