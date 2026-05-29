package es.binarycore.opencode.sdk.model.session;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * Polymorphic union type for tool execution state.
 * Discriminated by the {@code state} JSON field.
 */
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "state", defaultImpl = ToolStatePending.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = ToolStatePending.class,   name = "pending"),
    @JsonSubTypes.Type(value = ToolStateRunning.class,   name = "running"),
    @JsonSubTypes.Type(value = ToolStateCompleted.class, name = "completed"),
    @JsonSubTypes.Type(value = ToolStateError.class,     name = "error"),
})
public interface ToolState {}
