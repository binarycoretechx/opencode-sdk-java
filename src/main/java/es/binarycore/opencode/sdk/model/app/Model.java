package es.binarycore.opencode.sdk.model.app;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@JsonDeserialize(builder = Model.ModelBuilder.class)
public class Model {
    String id;
    String name;
    String provider;

    @JsonPOJOBuilder(withPrefix = "")
    public static class ModelBuilder {}
}
