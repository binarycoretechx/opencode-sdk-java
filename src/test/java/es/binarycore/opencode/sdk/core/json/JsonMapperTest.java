package es.binarycore.opencode.sdk.core.json;

import es.binarycore.opencode.sdk.core.exception.ApiConnectionException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class JsonMapperTest {

    private JsonMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = new JsonMapper();
    }

    @Test
    void deserialize_simpleObject_returnsCorrectValues() {
        // Given
        String json = "{\"name\":\"Alice\",\"age\":30}";

        // When
        var result = mapper.deserialize(json, SimpleDto.class);

        // Then
        assertThat(result.name).isEqualTo("Alice");
        assertThat(result.age).isEqualTo(30);
    }

    @Test
    void deserialize_unknownFields_ignored() {
        // Given
        String json = "{\"name\":\"Bob\",\"unknown\":\"ignored\"}";

        // When / Then — no exception thrown
        var result = mapper.deserialize(json, SimpleDto.class);
        assertThat(result.name).isEqualTo("Bob");
    }

    @Test
    void deserialize_invalidJson_throwsApiConnectionException() {
        // Given
        String json = "not-json";

        // When / Then
        assertThatThrownBy(() -> mapper.deserialize(json, SimpleDto.class))
                .isInstanceOf(ApiConnectionException.class);
    }

    @Test
    void serialize_nullFieldsOmitted() {
        // Given
        var dto = new SimpleDto(null, 5);

        // When
        String json = mapper.serialize(dto);

        // Then
        assertThat(json).doesNotContain("name");
        assertThat(json).contains("\"age\":5");
    }

    @Test
    void serialize_validObject_returnsJson() {
        // Given
        var dto = new SimpleDto("Test", 1);

        // When
        String json = mapper.serialize(dto);

        // Then
        assertThat(json).contains("\"name\":\"Test\"");
        assertThat(json).contains("\"age\":1");
    }

    static class SimpleDto {
        public String name;
        public int age;

        public SimpleDto() {}
        public SimpleDto(String name, int age) { this.name = name; this.age = age; }
    }
}
