package com.example.localsmartrestaurant.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PrintJobDto {
    private Long id;
    private String type;
    private String contentData;
    private String printerSystemName;
}
