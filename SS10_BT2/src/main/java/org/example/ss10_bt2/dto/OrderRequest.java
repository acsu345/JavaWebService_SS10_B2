package org.example.ss10_bt2.dto;

import lombok.Data;

@Data
public class OrderRequest {

    private Long userId;

    private Double totalAmount;
}
