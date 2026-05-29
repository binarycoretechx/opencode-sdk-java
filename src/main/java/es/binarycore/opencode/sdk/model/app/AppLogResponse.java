package es.binarycore.opencode.sdk.model.app;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@JsonDeserialize(builder = AppLogResponse.AppLogResponseBuilder.class)
public class AppLogResponse {
    boolean success;

    @JsonPOJOBuilder(withPrefix = "")
    public static class AppLogResponseBuilder {}
}
