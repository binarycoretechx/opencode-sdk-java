package es.binarycore.opencode.sdk.model.session;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@JsonDeserialize(builder = SessionInitResponse.SessionInitResponseBuilder.class)
public class SessionInitResponse {
    boolean success;

    @JsonPOJOBuilder(withPrefix = "")
    public static class SessionInitResponseBuilder {}
}
