package com.example.localsmartrestaurant.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.converter.MappingJackson2MessageConverter;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;
import org.springframework.web.socket.messaging.WebSocketStompClient;

@Configuration
public class WebSocketConfig {
    @Bean
    public WebSocketStompClient webSocketStompClient() {
        StandardWebSocketClient webSocketClient =
                new StandardWebSocketClient();

        WebSocketStompClient stompClient =
                new WebSocketStompClient(webSocketClient);

        stompClient.setMessageConverter(
                new MappingJackson2MessageConverter()
        );
        return stompClient;
    }

}
