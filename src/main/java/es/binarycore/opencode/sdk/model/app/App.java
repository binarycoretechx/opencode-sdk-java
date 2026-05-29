package es.binarycore.opencode.sdk.model.app;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@JsonDeserialize(builder = App.AppBuilder.class)
public class App {
    String version;
    String git;

    @JsonPOJOBuilder(withPrefix = "")
    public static class AppBuilder {}
}
