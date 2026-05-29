package es.binarycore.opencode.sdk.model.find;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class FindFilesParams {
    /** Search query for file names (maps to {@code ?query=} in the API). */
    String query;
}
