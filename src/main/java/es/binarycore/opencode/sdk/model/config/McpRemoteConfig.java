package es.binarycore.opencode.sdk.model.config;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@JsonDeserialize(builder = McpRemoteConfig.McpRemoteConfigBuilder.class)
public class McpRemoteConfig {
    String type;
    String url;

    @JsonPOJOBuilder(withPrefix = "")
    public static class McpRemoteConfigBuilder {}
}
