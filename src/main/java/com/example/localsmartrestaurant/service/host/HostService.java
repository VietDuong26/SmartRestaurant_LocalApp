package com.example.localsmartrestaurant.service.host;


import com.example.localsmartrestaurant.dto.MessageRequest;
import com.example.localsmartrestaurant.dto.RegistRequest;
import org.springframework.messaging.simp.stomp.StompSession;

public interface HostService {


    void setSession(StompSession session);

    void handleMessage(MessageRequest message);




}
