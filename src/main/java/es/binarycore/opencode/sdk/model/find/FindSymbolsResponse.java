package es.binarycore.opencode.sdk.model.find;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;
import java.util.List;

@Value
@Builder
@JsonDeserialize(builder = FindSymbolsResponse.FindSymbolsResponseBuilder.class)
public class FindSymbolsResponse {
    List<Symbol> symbols;

    @JsonPOJOBuilder(withPrefix = "")
    public static class FindSymbolsResponseBuilder {}
}
