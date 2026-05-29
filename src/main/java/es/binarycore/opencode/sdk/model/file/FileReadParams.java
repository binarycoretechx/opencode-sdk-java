package es.binarycore.opencode.sdk.model.file;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class FileReadParams {
    String path;
}
