# Contributing

Thank you for your interest in contributing to `opencode-sdk-java`.

## Requirements

- Java 17+
- Maven 3.6+

## Getting started

```bash
git clone <repo-url>
cd opencode-sdk-java
mvn clean verify
```

All 60+ tests must pass before opening a pull request.

## Code style

Follow the conventions in `docs/` and the project-level style guide:

- SOLID principles; one responsibility per class
- Lombok `@Value` + `@Builder` for DTOs — no mutable state in model classes
- `@Slf4j` + SLF4J for logging — no `System.out.println`
- `@RequiredArgsConstructor` for dependency injection via constructor
- Never log request/response bodies (may contain tokens or user messages)
- No nulls in public APIs — use `Optional` or document nullability explicitly

## Project structure

```
src/main/java/ai/opencode/sdk/
  OpencodeClient.java        # Public facade
  ClientOptions.java         # Configuration (Lombok @Builder with defaults)
  core/
    exception/               # Typed API exception hierarchy
    http/                    # HttpSender, JdkHttpSender, RetryHandler, ErrorHandler
    json/                    # JsonMapper (Jackson wrapper)
    sse/                     # SseReader (SSE stream parser)
  model/                     # Lombok DTOs organised by resource
  resources/                 # One class per API resource
```

## Adding a new endpoint

1. Add the DTO(s) under `src/main/java/ai/opencode/sdk/model/<resource>/` using `@Value @Builder @JsonDeserialize`.
2. Add the method to the corresponding `*Resource` class (or create a new one).
3. Expose the resource via `OpencodeClient`.
4. Add a WireMock integration test in `src/test/java/ai/opencode/sdk/resources/`.

## Running tests

```bash
# All tests
mvn test

# Unit tests only
mvn test -Dtest="JsonMapperTest,ErrorHandlerTest,RetryHandlerTest,SseReaderTest"

# Integration tests only
mvn test -Dtest="*IT"

# Full build + coverage report
mvn clean verify
# Report: target/site/jacoco/index.html
```

## Pull request checklist

- [ ] `mvn clean verify` passes (BUILD SUCCESS, 0 failures)
- [ ] New public methods have Javadoc
- [ ] New DTOs follow the `@Value @Builder @JsonDeserialize` pattern
- [ ] Integration test added for each new endpoint
- [ ] No secrets, tokens, or personal data in test fixtures
