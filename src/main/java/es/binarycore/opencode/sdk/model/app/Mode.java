package es.binarycore.opencode.sdk.model.app;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@JsonDeserialize(builder = Mode.ModeBuilder.class)
public class Mode {
    String id;
    String name;
    String description;

    @JsonPOJOBuilder(withPrefix = "")
    public static class ModeBuilder {}
}
