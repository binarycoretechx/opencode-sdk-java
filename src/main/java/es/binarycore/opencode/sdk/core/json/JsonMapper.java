package es.binarycore.opencode.sdk.core.json;

import es.binarycore.opencode.sdk.core.exception.ApiConnectionException;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.util.List;

/**
 * Thin wrapper around Jackson {@link ObjectMapper}.
 * Configured with sensible defaults for SDK use:
 * <ul>
 *   <li>Unknown JSON properties are ignored (forward compatibility).</li>
 *   <li>Null fields are omitted from serialized output.</li>
 *   <li>Java time types (Instant, OffsetDateTime) are supported.</li>
 * </ul>
 */
public class JsonMapper {

    private final ObjectMapper objectMapper;

    public JsonMapper() {
        this.objectMapper = new ObjectMapper()
                .registerModule(new JavaTimeModule())
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
                .setSerializationInclusion(JsonInclude.Include.NON_NULL);
    }

    /**
     * Deserializes a JSON string into the given type.
     *
     * @param json the JSON string
     * @param type the target class
     * @param <T>  the target type
     * @return deserialized object
     * @throws ApiConnectionException if JSON parsing fails
     */
    public <T> T deserialize(String json, Class<T> type) {
        try {
            return objectMapper.readValue(json, type);
        } catch (JsonProcessingException ex) {
            throw new ApiConnectionException("Error deserializing JSON response: " + ex.getMessage(), ex);
        }
    }

    /**
     * Deserializes a JSON array string into a {@link List} of the given element type.
     *
     * @param json        the JSON array string
     * @param elementType the list element class
     * @param <T>         the element type
     * @return deserialized list
     * @throws ApiConnectionException if JSON parsing fails
     */
    public <T> List<T> deserializeList(String json, Class<T> elementType) {
        try {
            CollectionType listType = objectMapper.getTypeFactory()
                    .constructCollectionType(List.class, elementType);
            return objectMapper.readValue(json, listType);
        } catch (JsonProcessingException ex) {
            throw new ApiConnectionException("Error deserializing JSON array response: " + ex.getMessage(), ex);
        }
    }

    /**
     * Serializes an object to a JSON string.
     *
     * @param obj the object to serialize
     * @return JSON string
     * @throws ApiConnectionException if serialization fails
     */
    public String serialize(Object obj) {
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (JsonProcessingException ex) {
            throw new ApiConnectionException("Error serializing request to JSON: " + ex.getMessage(), ex);
        }
    }
}
