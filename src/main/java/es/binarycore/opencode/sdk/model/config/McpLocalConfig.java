package es.binarycore.opencode.sdk.model.config;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;
import java.util.List;

@Value
@Builder
@JsonDeserialize(builder = McpLocalConfig.McpLocalConfigBuilder.class)
public class McpLocalConfig {
    String type;
    List<String> command;
    List<String> args;

    @JsonPOJOBuilder(withPrefix = "")
    public static class McpLocalConfigBuilder {}
}
