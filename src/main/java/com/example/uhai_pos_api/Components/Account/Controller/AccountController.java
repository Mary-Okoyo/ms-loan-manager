package com.example.uhai_pos_api.Components.Account.Controller;


import com.example.uhai_pos_api.Components.Account.Dto.AccountDto;
import com.example.uhai_pos_api.Components.Account.Entity.AccountEntity;
import com.example.uhai_pos_api.Components.Account.Service.AccountService;
import com.example.uhai_pos_api.Helper.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/pos/account")
public class AccountController {
    @Autowired
    private AccountService accountService;

    @GetMapping(path = "/getAllAcountByTypeId",
            produces = {"application/json; charset=UTF-8"})
    public ResponseEntity<ApiResponse<List<AccountEntity>>> getAllAccountByTypeId(
            @RequestParam("id")int id
    ) {
        return ResponseEntity.ok(accountService.getAllAccountByAccountTypeId(id));
    }

    @PostMapping("createOrUpdate")
    public ResponseEntity<ApiResponse> createOrUpdateAccount(
            @Valid @RequestBody AccountDto accountDto
    ) {
        return ResponseEntity.ok(accountService.createOrUpdateAccount(accountDto));
    }

    @GetMapping(path = "/getAllAccounts")
    public ResponseEntity<ApiResponse<List<AccountEntity>>> getAllAccounts()
    {
        return ResponseEntity.ok(accountService.getAllAccounts());
    }
}
