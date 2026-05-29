package es.binarycore.opencode.sdk.model.config;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;
import java.util.List;
import java.util.Map;

@Value
@Builder
@JsonDeserialize(builder = Config.ConfigBuilder.class)
public class Config {
    String model;
    KeybindsConfig keybinds;
    Map<String, McpLocalConfig> mcpLocal;
    Map<String, McpRemoteConfig> mcpRemote;
    List<ModeConfig> modes;

    @JsonPOJOBuilder(withPrefix = "")
    public static class ConfigBuilder {}
}
