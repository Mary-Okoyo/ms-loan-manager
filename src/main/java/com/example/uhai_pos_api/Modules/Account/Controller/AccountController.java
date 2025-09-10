package com.example.uhai_pos_api.Modules.Account.Controller;


import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Modules.Account.Dto.AccountDto;
import com.example.uhai_pos_api.Modules.Account.Entity.AccountEntity;
import com.example.uhai_pos_api.Modules.Account.Service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("api/v1/pos-accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping("create-or-update")
    public ResponseEntity<ApiResponse> createOrUpdateAccount(
            @Valid @RequestBody AccountDto accountDto
    ) {
        return ResponseEntity.ok(accountService.createOrUpdateAccount(accountDto));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<AccountEntity>>> getAllAccounts()
    {
        return ResponseEntity.ok(accountService.getAllAccounts());
    }

    @GetMapping(path = "by-type-id/{typeId}",
            produces = {"application/json; charset=UTF-8"})
    public ResponseEntity<ApiResponse<List<AccountEntity>>> getAllAccountByTypeId(
            @PathVariable int typeId
    ) {
        return ResponseEntity.ok(accountService.getAllAccountByAccountTypeId(typeId));
    }

    @GetMapping("{id}")
    public ResponseEntity<ApiResponse<AccountEntity>> getAccount(
            @PathVariable int id
    )
    {
        return ResponseEntity.ok(accountService.getAccount(id));
    }

}
