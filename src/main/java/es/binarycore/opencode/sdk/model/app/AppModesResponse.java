package es.binarycore.opencode.sdk.model.app;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;
import java.util.List;

@Value
@Builder
@JsonDeserialize(builder = AppModesResponse.AppModesResponseBuilder.class)
public class AppModesResponse {
    List<Mode> modes;

    @JsonPOJOBuilder(withPrefix = "")
    public static class AppModesResponseBuilder {}
}
