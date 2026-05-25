package org.example.ss10_bt2.dto;


import lombok.Data;

@Data
public class PaymentRequest {

    private Long orderId;

    private Long userId;

    private Double amount;
}
