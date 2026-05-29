package es.binarycore.opencode.sdk.model.session;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import lombok.Builder;
import lombok.Value;
import java.util.Map;

@Value
@Builder
@JsonDeserialize(builder = StepFinishPart.StepFinishPartBuilder.class)
public class StepFinishPart implements Part {
    String type;
    Map<String, Object> data;

    @JsonPOJOBuilder(withPrefix = "")
    public static class StepFinishPartBuilder {}
}
