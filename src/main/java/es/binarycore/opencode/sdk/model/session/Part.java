package es.binarycore.opencode.sdk.model.session;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * Polymorphic union type for message parts.
 * Discriminated by the {@code type} JSON field.
 */
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type", defaultImpl = TextPart.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = TextPart.class,       name = "text"),
    @JsonSubTypes.Type(value = FilePart.class,       name = "file"),
    @JsonSubTypes.Type(value = ToolPart.class,       name = "tool"),
    @JsonSubTypes.Type(value = SnapshotPart.class,   name = "snapshot"),
    @JsonSubTypes.Type(value = StepFinishPart.class, name = "step-finish"),
    @JsonSubTypes.Type(value = StepStartPart.class,  name = "step-start"),
})
public interface Part {}
