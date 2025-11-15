
package com.example;

import com.github.tomakehurst.wiremock.junit5.WireMockRuntimeInfo;
import com.github.tomakehurst.wiremock.junit5.WireMockTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.assertj.core.api.Assertions.assertThat;

@WireMockTest
class HelloModelTest {

    @Test
    @DisplayName("Given a model with messageToSend when calling sendMessage then send method on connection should be called")
    void sendMessageCallsConnectionWithMessageToSend() {
        // Arrange
        var spy = new NtfyConnectionSpy();
        var model = new HelloModel(spy);
        var message = "Hello World";

        // Act
        model.sendMessage(message);

        // Assert
        assertThat(spy.message).isEqualTo("Hello World");
    }

    @Test
    void sendMessageToFakeServer(WireMockRuntimeInfo wmRuntimeInfo) throws InterruptedException {
        // Arrange
        var con = new NtfyConnectionImpl("http://localhost:" + wmRuntimeInfo.getHttpPort());
        var model = new HelloModel(con);

        var message = "Hello World";

        stubFor(post("/mytopic")
                .willReturn(ok()));

        // Act
        model.sendMessage(message);
        
        // Vänta lite för att async-requesten ska slutföras
        Thread.sleep(500);

        // Assert
        verify(postRequestedFor(urlEqualTo("/mytopic"))
                .withRequestBody(equalTo("Hello World")));
    }
}
