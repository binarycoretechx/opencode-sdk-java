package es.binarycore.opencode.sdk.model.find;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@JsonDeserialize(builder = Symbol.SymbolBuilder.class)
public class Symbol {
    String name;
    String kind;
    String file;
    Integer line;

    @JsonPOJOBuilder(withPrefix = "")
    public static class SymbolBuilder {}
}
