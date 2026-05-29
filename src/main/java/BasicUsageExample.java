

import es.binarycore.opencode.sdk.ClientOptions;
import es.binarycore.opencode.sdk.OpencodeClient;
import es.binarycore.opencode.sdk.core.exception.NotFoundException;
import es.binarycore.opencode.sdk.core.exception.OpencodeApiException;
import es.binarycore.opencode.sdk.model.file.FileReadParams;
import es.binarycore.opencode.sdk.model.find.FindFilesParams;
import es.binarycore.opencode.sdk.model.find.FindTextParams;
import es.binarycore.opencode.sdk.model.session.SessionChatParams;

import java.time.Duration;

/**
 * Demonstrates the main features of the Opencode Java SDK.
 *
 * <p>Prerequisites: Opencode running ({@code opencode serve --port 4096}).
 * The API server listens on port 4096 by default; the UI frontend on 9999.
 */
public class BasicUsageExample {

    public static void main(String[] args) {
        // -----------------------------------------------------------------------
        // 1. Create client — port 4096 is the REST API (not the UI on 9999)
        // -----------------------------------------------------------------------
        OpencodeClient client = OpencodeClient.create(
                ClientOptions.builder()
                        .baseUrl("http://127.0.0.1:9999")
                        .timeout(Duration.ofSeconds(30))
                        .maxRetries(0)
                        .build()
        );

        // -----------------------------------------------------------------------
        // 2. Providers (via /config/providers)
        // -----------------------------------------------------------------------
        var providers = client.app().providers();
        System.out.println("Providers: " + providers.getProviders().size());

        // -----------------------------------------------------------------------
        // 3. Config
        // -----------------------------------------------------------------------
        var config = client.config().get();
        System.out.println("Config: " + config);

        // -----------------------------------------------------------------------
        // 4. Sessions — create, list, messages, delete
        // -----------------------------------------------------------------------
        var session = client.session().create();
        System.out.println("Created session: " + session.getId());

        var allSessions = client.session().list();
        System.out.println("Total sessions: " + allSessions.size());

        var messages = client.session().messages(session.getId());
        System.out.println("Message count: " + messages.size());

        client.session().delete(session.getId());
        System.out.println("Session deleted.");
        // -----------------------------------------------------------------------
        // 5. File operations
        // -----------------------------------------------------------------------
        var fileContent = client.file().read(
                FileReadParams.builder().path("pom.xml").build()
        );
        System.out.println("File type: " + fileContent.getType()
                + ", content length: " + fileContent.getContent().length());

        var fileStatus = client.file().status();
        System.out.println("Tracked files: " + fileStatus.size());

        // -----------------------------------------------------------------------
        // 6. Find
        // -----------------------------------------------------------------------
        var foundFiles = client.find().files(
                FindFilesParams.builder().query("Main").build()
        );
        System.out.println("Files matching 'Main': " + foundFiles.size());

        var textMatches = client.find().text(
                FindTextParams.builder().query("TODO").pattern("*.java").build()
        );
        System.out.println("TODO occurrences: " + textMatches.size());

        // -----------------------------------------------------------------------
        // 7. SSE event stream — read a few events and close
        // -----------------------------------------------------------------------
        try (var eventStream = client.event().list()) {
            eventStream
                    .limit(3)
                    .forEach(event -> System.out.println("Event: " + event));
        }

        // -----------------------------------------------------------------------
        // 8. Error handling
        // -----------------------------------------------------------------------
        try {
            client.session().delete("non-existent-id");
        } catch (NotFoundException e) {
            System.err.println("Session not found: " + e.getMessage());
        } catch (OpencodeApiException e) {
            System.err.println("API error " + e.getStatusCode() + ": " + e.getMessage());
        }
    }
}
