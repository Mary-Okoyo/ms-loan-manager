package com.example.uhai_pos_api.Account.Controller;


import com.example.uhai_pos_api.Account.Dto.AccountDto;
import com.example.uhai_pos_api.Account.Service.AccountService;
import com.example.uhai_pos_api.Helper.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/pos/account")
public class AccountController {
    @Autowired
    private AccountService accountService;

    @GetMapping(path = "/getAllAcountByTypeId",
            produces = {"application/json; charset=UTF-8"})
    public ResponseEntity<ApiResponse> getAllAccountByTypeId(
            @RequestParam("id")int id
    ) {
        final ApiResponse accountEntityList = accountService.getAllAccountByAccountTypeId(id);
        return ResponseEntity.ok(accountEntityList);
    }

    @PostMapping("createOrUpdate")
    public ResponseEntity<ApiResponse> createOrUpdateAccount(
            @RequestBody AccountDto accountDto
    ) {
        return ResponseEntity.ok(accountService.createOrUpdateAccount(accountDto));
    }

}
