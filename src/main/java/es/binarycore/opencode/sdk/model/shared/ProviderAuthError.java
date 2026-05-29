package es.binarycore.opencode.sdk.model.shared;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@JsonDeserialize(builder = ProviderAuthError.ProviderAuthErrorBuilder.class)
public class ProviderAuthError {
    String message;
    String name;
    String provider;

    @JsonPOJOBuilder(withPrefix = "")
    public static class ProviderAuthErrorBuilder {}
}
