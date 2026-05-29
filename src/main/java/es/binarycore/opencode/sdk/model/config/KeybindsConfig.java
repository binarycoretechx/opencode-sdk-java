package es.binarycore.opencode.sdk.model.config;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;
import java.util.Map;

@Value
@Builder
@JsonDeserialize(builder = KeybindsConfig.KeybindsConfigBuilder.class)
public class KeybindsConfig {
    Map<String, String> bindings;

    @JsonPOJOBuilder(withPrefix = "")
    public static class KeybindsConfigBuilder {}
}
