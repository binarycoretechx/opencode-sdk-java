package es.binarycore.opencode.sdk.model.session;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;
import java.util.List;

@Value
@Builder
@JsonDeserialize(builder = SessionListResponse.SessionListResponseBuilder.class)
public class SessionListResponse {
    List<Session> sessions;

    @JsonPOJOBuilder(withPrefix = "")
    public static class SessionListResponseBuilder {}
}
