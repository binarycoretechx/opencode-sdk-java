package es.binarycore.opencode.sdk.model.app;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class AppLogParams {
    String message;
    String level;
}
