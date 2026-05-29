package es.binarycore.opencode.sdk.model.app;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;

import java.util.List;
import java.util.Map;

@Value
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonDeserialize(builder = AppProvidersResponse.AppProvidersResponseBuilder.class)
public class AppProvidersResponse {
    List<Provider> providers;
    /** Default model per provider: {@code {providerID -> modelID}}. */
    @JsonProperty("default")
    Map<String, String> defaultModels;

    @JsonPOJOBuilder(withPrefix = "")
    public static class AppProvidersResponseBuilder {}
}
