package es.binarycore.opencode.sdk.model.session;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;
import java.time.Instant;

@Value
@Builder
@JsonDeserialize(builder = Session.SessionBuilder.class)
public class Session {
    String id;
    String title;
    Instant createdAt;
    Instant updatedAt;

    @JsonPOJOBuilder(withPrefix = "")
    public static class SessionBuilder {}
}
