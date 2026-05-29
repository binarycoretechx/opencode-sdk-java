package es.binarycore.opencode.sdk.model.session;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class FilePartInput {
    String type;
    String path;
}
