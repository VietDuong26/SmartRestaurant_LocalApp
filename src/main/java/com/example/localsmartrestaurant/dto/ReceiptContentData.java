package com.example.localsmartrestaurant.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ReceiptContentData {
    private String shopName;
    private String phoneNumber;
    private String shopAddress;
    private Long orderId;
    private String tableName;
    private String areaName;
    private LocalDateTime createdAt;
    private Integer totalItems;
    private BigDecimal totalAmount;
    private String paymentMethod;
    private List<OrderItemDto> items;
}
