package com.example.localsmartrestaurant.dto;

import com.example.localsmartrestaurant.common.HostCommand;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class MessageRequest<T>{
    private String id;
    private HostCommand command;
    private T t;
}
