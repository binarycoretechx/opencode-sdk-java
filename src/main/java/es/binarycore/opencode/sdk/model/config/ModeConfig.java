package es.binarycore.opencode.sdk.model.config;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@JsonDeserialize(builder = ModeConfig.ModeConfigBuilder.class)
public class ModeConfig {
    String id;
    String model;
    String prompt;

    @JsonPOJOBuilder(withPrefix = "")
    public static class ModeConfigBuilder {}
}
