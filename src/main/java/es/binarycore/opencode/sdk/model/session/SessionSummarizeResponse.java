package es.binarycore.opencode.sdk.model.session;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@JsonDeserialize(builder = SessionSummarizeResponse.SessionSummarizeResponseBuilder.class)
public class SessionSummarizeResponse {
    boolean success;

    @JsonPOJOBuilder(withPrefix = "")
    public static class SessionSummarizeResponseBuilder {}
}
