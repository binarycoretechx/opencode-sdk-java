package es.binarycore.opencode.sdk.core.http;

import es.binarycore.opencode.sdk.core.exception.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.net.http.HttpResponse;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

class ErrorHandlerTest {

    private ErrorHandler errorHandler;

    @BeforeEach
    void setUp() {
        errorHandler = new ErrorHandler();
    }

    @Test
    void check_200_doesNotThrow() {
        // Given
        var response = mockResponse(200, "");

        // When / Then
        assertThatNoException().isThrownBy(() -> errorHandler.check(response));
    }

    @Test
    void check_400_throwsBadRequestException() {
        assertThatThrownBy(() -> errorHandler.check(mockResponse(400, "bad")))
                .isInstanceOf(BadRequestException.class)
                .extracting(ex -> ((BadRequestException) ex).getStatusCode())
                .isEqualTo(400);
    }

    @Test
    void check_401_throwsAuthenticationException() {
        assertThatThrownBy(() -> errorHandler.check(mockResponse(401, "unauth")))
                .isInstanceOf(AuthenticationException.class);
    }

    @Test
    void check_403_throwsPermissionDeniedException() {
        assertThatThrownBy(() -> errorHandler.check(mockResponse(403, "forbidden")))
                .isInstanceOf(PermissionDeniedException.class);
    }

    @Test
    void check_404_throwsNotFoundException() {
        assertThatThrownBy(() -> errorHandler.check(mockResponse(404, "not found")))
                .isInstanceOf(NotFoundException.class);
    }

    @Test
    void check_422_throwsUnprocessableEntityException() {
        assertThatThrownBy(() -> errorHandler.check(mockResponse(422, "invalid")))
                .isInstanceOf(UnprocessableEntityException.class);
    }

    @Test
    void check_429_throwsRateLimitException() {
        assertThatThrownBy(() -> errorHandler.check(mockResponse(429, "slow down")))
                .isInstanceOf(RateLimitException.class);
    }

    @Test
    void check_500_throwsInternalServerException() {
        assertThatThrownBy(() -> errorHandler.check(mockResponse(500, "server error")))
                .isInstanceOf(InternalServerException.class);
    }

    @Test
    void check_503_throwsInternalServerException() {
        assertThatThrownBy(() -> errorHandler.check(mockResponse(503, "unavailable")))
                .isInstanceOf(InternalServerException.class)
                .extracting(ex -> ((InternalServerException) ex).getStatusCode())
                .isEqualTo(503);
    }

    @SuppressWarnings("unchecked")
    private HttpResponse<String> mockResponse(int status, String body) {
        HttpResponse<String> resp = mock(HttpResponse.class);
        when(resp.statusCode()).thenReturn(status);
        when(resp.body()).thenReturn(body);
        return resp;
    }
}
