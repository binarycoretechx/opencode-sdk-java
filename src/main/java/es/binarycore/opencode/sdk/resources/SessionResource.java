package es.binarycore.opencode.sdk.resources;

import es.binarycore.opencode.sdk.ClientOptions;
import es.binarycore.opencode.sdk.core.http.HttpRequestSpec;
import es.binarycore.opencode.sdk.core.http.HttpSender;
import es.binarycore.opencode.sdk.core.json.JsonMapper;
import es.binarycore.opencode.sdk.model.session.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
/**
 * Provides access to all Opencode {@code /session} endpoints.
 */
@Slf4j
@RequiredArgsConstructor
public class SessionResource {

    private final HttpSender httpSender;
    private final JsonMapper jsonMapper;
    private final ClientOptions options;

    /** POST /session */
    public Session create() {
        log.debug("SessionResource.create()");
        return httpSender.send(
                HttpRequestSpec.builder().method("POST").path("/session").build(),
                Session.class
        );
    }

    /** GET /session */
    public List<Session> list() {
        log.debug("SessionResource.list()");
        return httpSender.sendList(
                HttpRequestSpec.builder().method("GET").path("/session").build(),
                Session.class
        );
    }

    /** DELETE /session/{id} */
    public boolean delete(String id) {
        log.debug("SessionResource.delete(id={})", id);
        return httpSender.send(
                HttpRequestSpec.builder().method("DELETE").path("/session/" + id).build(),
                Boolean.class
        );
    }

    /** POST /session/{id}/abort */
    public SessionAbortResponse abort(String id) {
        log.debug("SessionResource.abort(id={})", id);
        return httpSender.send(
                HttpRequestSpec.builder().method("POST").path("/session/" + id + "/abort").build(),
                SessionAbortResponse.class
        );
    }

    /** POST /session/{id}/chat */
    public AssistantMessage chat(String id, SessionChatParams params) {
        log.debug("SessionResource.chat(id={})", id);
        return httpSender.send(
                HttpRequestSpec.builder().method("POST").path("/session/" + id + "/chat").body(params).build(),
                AssistantMessage.class
        );
    }

    /** POST /session/{id}/init */
    public SessionInitResponse init(String id, SessionInitParams params) {
        log.debug("SessionResource.init(id={})", id);
        return httpSender.send(
                HttpRequestSpec.builder().method("POST").path("/session/" + id + "/init").body(params).build(),
                SessionInitResponse.class
        );
    }

    /** GET /session/{id}/message */
    public List<Message> messages(String id) {
        log.debug("SessionResource.messages(id={})", id);
        return httpSender.sendList(
                HttpRequestSpec.builder().method("GET").path("/session/" + id + "/message").build(),
                Message.class
        );
    }

    /** POST /session/{id}/revert */
    public Session revert(String id, SessionRevertParams params) {
        log.debug("SessionResource.revert(id={})", id);
        return httpSender.send(
                HttpRequestSpec.builder().method("POST").path("/session/" + id + "/revert").body(params).build(),
                Session.class
        );
    }

    /** POST /session/{id}/share */
    public Session share(String id) {
        log.debug("SessionResource.share(id={})", id);
        return httpSender.send(
                HttpRequestSpec.builder().method("POST").path("/session/" + id + "/share").build(),
                Session.class
        );
    }

    /** POST /session/{id}/summarize */
    public SessionSummarizeResponse summarize(String id, SessionSummarizeParams params) {
        log.debug("SessionResource.summarize(id={})", id);
        return httpSender.send(
                HttpRequestSpec.builder().method("POST").path("/session/" + id + "/summarize").body(params).build(),
                SessionSummarizeResponse.class
        );
    }

    /** POST /session/{id}/unrevert */
    public Session unrevert(String id) {
        log.debug("SessionResource.unrevert(id={})", id);
        return httpSender.send(
                HttpRequestSpec.builder().method("POST").path("/session/" + id + "/unrevert").build(),
                Session.class
        );
    }

    /** POST /session/{id}/unshare */
    public Session unshare(String id) {
        log.debug("SessionResource.unshare(id={})", id);
        return httpSender.send(
                HttpRequestSpec.builder().method("POST").path("/session/" + id + "/unshare").build(),
                Session.class
        );
    }
}
