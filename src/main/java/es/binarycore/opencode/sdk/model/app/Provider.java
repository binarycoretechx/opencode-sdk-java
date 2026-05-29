package es.binarycore.opencode.sdk.model.app;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;

import java.util.List;
import java.util.Map;

@Value
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonDeserialize(builder = Provider.ProviderBuilder.class)
public class Provider {
    String id;
    String source;
    String name;
    List<String> env;
    /** Models keyed by model ID. */
    Map<String, Model> models;

    @JsonPOJOBuilder(withPrefix = "")
    public static class ProviderBuilder {}
}
