package com.example.localsmartrestaurant.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class KitchenContentData {
    private String tableName;
    private String areaName;
    private String userName;
    private LocalDateTime createdAt;
    private Integer totalItems;
    private List<OrderItemDto> items;
}
