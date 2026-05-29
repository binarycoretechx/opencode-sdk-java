package es.binarycore.opencode.sdk.model.session;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@JsonDeserialize(builder = SessionDeleteResponse.SessionDeleteResponseBuilder.class)
public class SessionDeleteResponse {
    boolean success;

    @JsonPOJOBuilder(withPrefix = "")
    public static class SessionDeleteResponseBuilder {}
}
