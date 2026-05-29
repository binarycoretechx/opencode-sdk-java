package es.binarycore.opencode.sdk.model.session;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@JsonDeserialize(builder = SymbolSource.SymbolSourceBuilder.class)
public class SymbolSource {
    String name;
    String kind;
    String file;

    @JsonPOJOBuilder(withPrefix = "")
    public static class SymbolSourceBuilder {}
}
