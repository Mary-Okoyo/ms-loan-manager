package com.pezesha.loanmanager.controller;

import com.pezesha.loanmanager.common.WsResponse;
import com.pezesha.loanmanager.dto.request.NewAccountRequest;
import com.pezesha.loanmanager.service.AccountService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService service;

    @PostMapping("create")
    public WsResponse create(@Valid @RequestBody NewAccountRequest newAccountRequest) {
        return service.create(newAccountRequest);
    }

    @PostMapping("delete/{accountNumber}")
    public WsResponse delete(@PathVariable @NotBlank(message = "Account Number must not be blank") String accountNumber) {
        return service.delete(accountNumber);
    }

    @PostMapping("delete/{accountNumber}")
    public WsResponse delete(@PathVariable @NotBlank(message = "Account Number must not be blank") String accountNumber) {
        return service.delete(accountNumber);
    }
}
