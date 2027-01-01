package com.example.localsmartrestaurant.service.host;


import com.example.localsmartrestaurant.dto.MessageRequest;
import com.example.localsmartrestaurant.dto.SignUpRequest;
import org.springframework.messaging.simp.stomp.StompSession;

import java.util.List;

public interface HostService {


    void setSession(StompSession session);

    void handleMessage(MessageRequest message);

    void signUp(SignUpRequest request);

    List<String> getAllSystemName();
}
