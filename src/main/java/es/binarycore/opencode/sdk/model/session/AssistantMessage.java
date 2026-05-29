package es.binarycore.opencode.sdk.model.session;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;
import java.time.Instant;
import java.util.List;

@Value
@Builder
@JsonDeserialize(builder = AssistantMessage.AssistantMessageBuilder.class)
public class AssistantMessage {
    String id;
    String role;
    List<Part> parts;
    Instant createdAt;

    @JsonPOJOBuilder(withPrefix = "")
    public static class AssistantMessageBuilder {}
}
