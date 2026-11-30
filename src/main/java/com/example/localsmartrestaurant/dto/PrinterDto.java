package com.example.localsmartrestaurant.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PrinterDto {
    private Long id;
    private String name;
    private String systemName;
    private String ipAddress;
    private Integer port;
    private String type;
    private String ruleName;
}
