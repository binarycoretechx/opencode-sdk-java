package es.binarycore.opencode.sdk.model.session;

import lombok.Builder;
import lombok.Value;
import java.util.List;

@Value
@Builder
public class SessionChatParams {
    List<Object> parts;
    String mode;
    String model;
}
