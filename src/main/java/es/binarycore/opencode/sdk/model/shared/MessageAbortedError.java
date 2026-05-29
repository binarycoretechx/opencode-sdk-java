package es.binarycore.opencode.sdk.model.shared;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@JsonDeserialize(builder = MessageAbortedError.MessageAbortedErrorBuilder.class)
public class MessageAbortedError {
    String message;
    String name;

    @JsonPOJOBuilder(withPrefix = "")
    public static class MessageAbortedErrorBuilder {}
}
