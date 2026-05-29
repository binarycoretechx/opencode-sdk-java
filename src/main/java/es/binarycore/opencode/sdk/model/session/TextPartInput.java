package es.binarycore.opencode.sdk.model.session;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class TextPartInput {
    String type;
    String text;
}
