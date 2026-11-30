package com.example.localsmartrestaurant.config;

import com.example.localsmartrestaurant.dto.MessageRequest;
import com.example.localsmartrestaurant.service.host.HostService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.lang.Nullable;
import org.springframework.messaging.converter.MappingJackson2MessageConverter;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaders;
import org.springframework.messaging.simp.stomp.StompSession;
import org.springframework.messaging.simp.stomp.StompSessionHandler;
import org.springframework.stereotype.Service;
import org.springframework.web.socket.WebSocketHttpHeaders;
import org.springframework.web.socket.messaging.WebSocketStompClient;

import java.lang.reflect.Type;

@Service
@RequiredArgsConstructor
@Slf4j
public class HostStompSessionHandler implements StompSessionHandler {
    private final HostService hostService;

    final WebSocketStompClient stompClient;

    @Value("${ws.base-url}")
    String baseUrl;
    @Value("${host-device-id}")
    Long hostId;
    @Value("${host-device-token}")
    String token;

    @Override
    public void afterConnected(StompSession session,
                               StompHeaders connectedHeaders) {
        //tự động connect tới ws, cái này để đăng ký lắng nghe destination
        log.info("Connected to server");
        session.subscribe("/host/" + hostId, this);
        hostService.setSession(session);
    }

    @Override
    public void handleException(StompSession session,
                                @Nullable StompCommand command,
                                StompHeaders headers,
                                byte[] payload,
                                Throwable exception) {
        log.error("Exception", exception);
    }

    @Override
    public void handleTransportError(StompSession session, Throwable exception) {
        log.error("Exception", exception);
        connect();
    }


    @Override
    public Type getPayloadType(StompHeaders headers) {
        return MessageRequest.class;
    }

    @Override
    public void handleFrame(StompHeaders headers, Object payload) {
        String message = headers.getFirst("message");
        if (message != null) {
            System.out.println("Error: " + message);
        }
        hostService.handleMessage((MessageRequest) payload);
    }

    public void connect() {
        if (baseUrl != null && !baseUrl.isBlank() && token != null && !token.isBlank()) {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.registerModule(new JavaTimeModule());
            stompClient.setMessageConverter(new MappingJackson2MessageConverter(objectMapper));
            StompHeaders connectHeaders = new StompHeaders();
            connectHeaders.add("Authorization", "Bearer " + token);
            stompClient.connectAsync(
                    baseUrl,
                    new WebSocketHttpHeaders(),
                    connectHeaders,
                    this
            );
        }
    }
}
