package es.binarycore.opencode.sdk.model.event;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;

/**
 * Represents a single SSE event emitted by the Opencode event stream.
 * The {@code type} field discriminates between event kinds.
 */
@Value
@Builder
@JsonDeserialize(builder = EventListResponse.EventListResponseBuilder.class)
public class EventListResponse {
    String type;
    Object properties;

    @JsonPOJOBuilder(withPrefix = "")
    public static class EventListResponseBuilder {}
}
