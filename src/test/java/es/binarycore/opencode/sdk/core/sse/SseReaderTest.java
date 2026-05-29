package es.binarycore.opencode.sdk.core.sse;

import es.binarycore.opencode.sdk.core.json.JsonMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.*;

class SseReaderTest {

    private JsonMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = new JsonMapper();
    }

    @Test
    void parse_singleEvent_returnsOneObject() {
        // Given
        Stream<String> lines = Stream.of("data: {\"name\":\"Alice\"}");

        // When
        List<SimpleDto> result = SseReader.parse(lines, SimpleDto.class, mapper).toList();

        // Then
        assertThat(result).hasSize(1);
        assertThat(result.get(0).name).isEqualTo("Alice");
    }

    @Test
    void parse_multipleEvents_returnsAll() {
        // Given
        Stream<String> lines = Stream.of(
                "data: {\"name\":\"A\"}",
                "",
                "data: {\"name\":\"B\"}",
                "",
                "data: {\"name\":\"C\"}"
        );

        // When
        List<SimpleDto> result = SseReader.parse(lines, SimpleDto.class, mapper).toList();

        // Then
        assertThat(result).hasSize(3);
        assertThat(result.get(1).name).isEqualTo("B");
    }

    @Test
    void parse_doneMarker_isIgnored() {
        // Given
        Stream<String> lines = Stream.of(
                "data: {\"name\":\"X\"}",
                "data: [DONE]"
        );

        // When
        List<SimpleDto> result = SseReader.parse(lines, SimpleDto.class, mapper).toList();

        // Then
        assertThat(result).hasSize(1);
    }

    @Test
    void parse_emptyDataLines_areIgnored() {
        // Given
        Stream<String> lines = Stream.of(
                "data: ",
                "data: {\"name\":\"Y\"}"
        );

        // When
        List<SimpleDto> result = SseReader.parse(lines, SimpleDto.class, mapper).toList();

        // Then
        assertThat(result).hasSize(1);
        assertThat(result.get(0).name).isEqualTo("Y");
    }

    @Test
    void parse_nonDataLines_areIgnored() {
        // Given
        Stream<String> lines = Stream.of(
                "event: update",
                "id: 42",
                "data: {\"name\":\"Z\"}",
                ": comment"
        );

        // When
        List<SimpleDto> result = SseReader.parse(lines, SimpleDto.class, mapper).toList();

        // Then
        assertThat(result).hasSize(1);
    }

    @Test
    void parse_malformedJson_isSkippedWithoutException() {
        // Given
        Stream<String> lines = Stream.of(
                "data: not-json",
                "data: {\"name\":\"Valid\"}"
        );

        // When / Then — no exception thrown
        List<SimpleDto> result = SseReader.parse(lines, SimpleDto.class, mapper).toList();
        assertThat(result).hasSize(1);
        assertThat(result.get(0).name).isEqualTo("Valid");
    }

    static class SimpleDto {
        public String name;
    }
}
