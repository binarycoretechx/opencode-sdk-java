package es.binarycore.opencode.sdk.model.tui;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class TuiAppendPromptParams {
    String text;
}
