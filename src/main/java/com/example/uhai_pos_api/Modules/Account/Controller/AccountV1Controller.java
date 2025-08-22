package com.example.uhai_pos_api.Modules.Account.Controller;


import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Modules.Account.Dto.AccountDto;
import com.example.uhai_pos_api.Modules.Account.Service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("api/v1/pos-accounts")
@RequiredArgsConstructor
public class AccountV1Controller {

    private final AccountService accountService;

    @PostMapping("create-or-update")
    public ResponseEntity<ApiResponse> createOrUpdateAccount(
            @Valid @RequestBody AccountDto accountDto
    ) {
        return ResponseEntity.ok(accountService.createOrUpdateAccount(accountDto));
    }

}
