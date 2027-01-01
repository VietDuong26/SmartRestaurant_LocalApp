package com.example.localsmartrestaurant.config;

import com.example.localsmartrestaurant.common.ToastNotificationManager;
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

import javax.swing.*;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

@Service
@RequiredArgsConstructor
@Slf4j
public class HostStompSessionHandler implements StompSessionHandler {
    private final HostService hostService;

    final WebSocketStompClient stompClient;
    private final ToastNotificationManager toastManager;

    private String baseUrl;
    private Long hostId;
    private String token;

    @Override
    public void afterConnected(StompSession session,
                               StompHeaders connectedHeaders) {
        //tự động connect tới ws, cái này để đăng ký lắng nghe destination
        toastManager.showInfo("SmartRestaurant","Đã kết nối thành công");
        session.subscribe("/host/" + hostId, this);
        hostService.setSession(session);

    }

    @Override
    public void handleException(StompSession session,
                                @Nullable StompCommand command,
                                StompHeaders headers,
                                byte[] payload,
                                Throwable exception) {
    }

    @Override
    public void handleTransportError(StompSession session, Throwable exception) {
        toastManager.showError("SmartRestaurant","Mất kết nối tới máy chủ.\nChờ trong giây lát");

        Timer timer = new Timer(5000, e -> {
            StompSession currentSession = hostService.getSession();
            if (hostService.getSession() != session) {
                return;
            }
            if (currentSession != null) {
                if (currentSession.isConnected()) {
                    currentSession.disconnect();
                }

                hostService.setSession(null);
            }
            connect();});
        timer.setRepeats(false);
        timer.start();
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
        Path settingFile = Paths.get(
                System.getenv("APPDATA"),
                "SmartRestaurant",
                "application.properties"
        );
        if (Files.exists(settingFile)) {
            try (InputStream reader = Files.newInputStream(settingFile)) {

                Properties properties = new Properties();
                properties.load(reader);
                this.baseUrl = properties.getProperty("ws.base-url");
                this.token = properties.getProperty("host-device-token");
                this.hostId = Long.valueOf(
                        properties.getProperty("host-device-id")
                );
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
            } catch (Exception e) {
                log.error("Cannot read application.properties", e);
            }
        }
    }
}
