package es.binarycore.opencode.sdk.model.session;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@JsonDeserialize(builder = SessionAbortResponse.SessionAbortResponseBuilder.class)
public class SessionAbortResponse {
    boolean success;

    @JsonPOJOBuilder(withPrefix = "")
    public static class SessionAbortResponseBuilder {}
}
