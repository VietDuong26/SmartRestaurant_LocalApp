package com.example.localsmartrestaurant.controller;

import com.example.localsmartrestaurant.config.HostStompSessionHandler;
import com.example.localsmartrestaurant.dto.SignUpRequest;
import com.example.localsmartrestaurant.service.host.HostService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins={"https://app.smartrestaurant.tech","http://localhost:5174"})
@RestController
@RequestMapping("/host-device")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
public class HostDeviceController {
    HostService service;
    HostStompSessionHandler handler;
    @PostMapping("/sign-up")
    ResponseEntity<?> signUp(
            @RequestBody SignUpRequest request
            ){
        service.signUp(request);
        handler.connect();
        return ResponseEntity.status(200).body("Thành công");
    }
    @GetMapping("/printers")
    ResponseEntity<List<String>> getPrinters(
    ){
        return ResponseEntity.status(200).body(service.getAllSystemName());
    }
}
