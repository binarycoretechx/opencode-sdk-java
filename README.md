# opencode-sdk-java

Java client library for the [Opencode](https://opencode.ai) API.

- Java 17+
- Zero transitive dependencies (backed by `java.net.http.HttpClient`)
- Automatic retries with exponential backoff
- SSE streaming via `java.util.stream.Stream`
- Lombok + Jackson — immutable, builder-friendly DTOs

---

## Installation

```xml
<dependency>
    <groupId>ai.opencode</groupId>
    <artifactId>opencode-sdk-java</artifactId>
    <version>0.1.0</version>
</dependency>
```

---

## Quickstart

```java
import es.binarycore.opencode.sdk.OpencodeClient;
import es.binarycore.opencode.sdk.ClientOptions;

// Default options (base URL: http://localhost:9000, timeout: 60 s, retries: 2)
OpencodeClient client = OpencodeClient.create();

        // Or with custom configuration
        OpencodeClient client = OpencodeClient.create(
                ClientOptions.builder()
                        .baseUrl("http://localhost:9000")
                        .timeout(Duration.ofSeconds(30))
                        .maxRetries(3)
                        .defaultHeaders(Map.of("Authorization", "Bearer <token>"))
                        .build()
        );
```

---

## API Reference

### App — `/app`

```java
App          app  = client.app().get();
AppInitResponse  = client.app().init();
AppLogResponse   = client.app().log(AppLogParams.builder().build());
AppModesResponse = client.app().modes();
AppProvidersResponse = client.app().providers();
```

### Config — `/config`

```java
Config config = client.config().get();
```

### Event — `/event` (SSE stream)

```java
try (Stream<EventListResponse> events = client.event().list()) {
    events.forEach(event -> System.out.println(event.getType()));
}
```

### File — `/file`

```java
FileReadResponse  content = client.file().read(
    FileReadParams.builder().path("/src/Main.java").build()
);
FileStatusResponse status = client.file().status();
```

### Find — `/find`

```java
FindFilesResponse   files   = client.find().files(FindFilesParams.builder().pattern("*.java").build());
FindSymbolsResponse symbols = client.find().symbols(FindSymbolsParams.builder().query("MyClass").build());
FindTextResponse    text    = client.find().text(FindTextParams.builder().query("TODO").build());
```

### Session — `/session`

```java
Session session = client.session().create();
List<Session> all = client.session().list();

AssistantMessage reply = client.session().chat(
    session.getId(),
    SessionChatParams.builder().message("Hello").build()
);

SessionMessagesResponse msgs = client.session().messages(session.getId());
client.session().abort(session.getId());
client.session().delete(session.getId());
```

### TUI — `/tui`

```java
TuiAppendPromptResponse r = client.tui().appendPrompt(
    TuiAppendPromptParams.builder().text("Fix the build").build()
);
TuiOpenHelpResponse help = client.tui().openHelp();
```

---

## Error handling

All HTTP errors are mapped to typed exceptions in `ai.opencode.sdk.core.exception`:

| Exception | HTTP status |
|---|---|
| `BadRequestException` | 400 |
| `AuthenticationException` | 401 |
| `PermissionDeniedException` | 403 |
| `NotFoundException` | 404 |
| `UnprocessableEntityException` | 422 |
| `RateLimitException` | 429 |
| `InternalServerException` | 500 |
| `ApiConnectionException` | network / timeout |

All inherit from `OpencodeApiException`.

```java
try {
    client.session().delete("unknown-id");
} catch (NotFoundException e) {
    System.err.println("Session not found: " + e.getMessage());
} catch (OpencodeApiException e) {
    System.err.println("API error " + e.getStatusCode() + ": " + e.getMessage());
}
```

---

## Retry policy

Retries are enabled by default (`maxRetries=2`). Retryable conditions:

- `ApiConnectionException` (network errors)
- `RateLimitException` (HTTP 429)
- `InternalServerException` (HTTP 500)
- HTTP 408 / 409

Backoff: `500 ms × 2^attempt`, capped at 16 s.

Disable retries:

```java
ClientOptions.builder().maxRetries(0).build()
```

---

## Building from source

```bash
./mvnw clean verify
```

Requires Java 17+ and Maven 3.6+. The full path to Maven can be configured in the project if the wrapper is not present:

```bash
/path/to/mvn clean verify
```

Test report: `target/surefire-reports/`  
Coverage report: `target/site/jacoco/index.html`

---

## License

Apache-2.0
