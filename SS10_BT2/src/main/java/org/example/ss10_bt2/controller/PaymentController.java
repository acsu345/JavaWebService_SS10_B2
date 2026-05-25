package org.example.ss10_bt2.controller;

import lombok.RequiredArgsConstructor;
import org.example.ss10_bt2.dto.PaymentRequest;
import org.example.ss10_bt2.service.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/pay")
    public String pay(
            @RequestBody PaymentRequest request) {

        return paymentService.pay(request);
    }
}