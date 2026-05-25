package org.example.ss10_bt2.controller;

import lombok.RequiredArgsConstructor;
import org.example.ss10_bt2.dto.AccountRequest;
import org.example.ss10_bt2.service.AccountService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public String createAccount(
            @RequestBody AccountRequest request) {

        return accountService.createAccount(request);
    }
}