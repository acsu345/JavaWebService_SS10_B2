package org.example.ss10_bt2.controller;

import lombok.RequiredArgsConstructor;
import org.example.ss10_bt2.dto.OrderRequest;
import org.example.ss10_bt2.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public String createOrder(
            @RequestBody OrderRequest request) {

        return orderService.createOrder(request);
    }
}
