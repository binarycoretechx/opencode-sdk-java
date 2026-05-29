package es.binarycore.opencode.sdk.model.find;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class FindTextParams {
    String query;
    String pattern;
}
