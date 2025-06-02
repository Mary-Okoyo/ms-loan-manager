package com.example.uhai_pos_api.Account.Controller;

import com.example.uhai_pos_api.Account.Dto.AccountDto;
import com.example.uhai_pos_api.Account.Entity.AccountEntity;
import com.example.uhai_pos_api.Account.Service.AccountService;
import com.example.uhai_pos_api.AccountType.Entity.PosAccountTypeEntity;
import com.example.uhai_pos_api.Helper.ApiResponse;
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
    public ResponseEntity<ApiResponse> getAllAcountByTypeId(
            @RequestParam("id")int id
    ) {
        final ApiResponse accountEntityList = accountService.getAllAccountByAccountTypeId(id);
        return ResponseEntity.ok(accountEntityList);
    }

    @PostMapping("create")
    public ResponseEntity<ApiResponse> createAccount(
            @RequestBody AccountDto accountDto
    ) {
        return ResponseEntity.ok(accountService.createAccount(accountDto));
    }

}
