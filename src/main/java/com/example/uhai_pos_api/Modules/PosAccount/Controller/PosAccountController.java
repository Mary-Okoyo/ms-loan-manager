package com.example.uhai_pos_api.Modules.PosAccount.Controller;


import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Modules.PosAccount.Dto.PosAccountDto;
import com.example.uhai_pos_api.Modules.PosAccount.Entity.PosAccountEntity;
import com.example.uhai_pos_api.Modules.PosAccount.Service.PosAccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("api/v1/pos-accounts")
@RequiredArgsConstructor
public class PosAccountController {

    private final PosAccountService posAccountService;

    @PostMapping("create-or-update")
    public ResponseEntity<ApiResponse> createOrUpdateAccount(
            @Valid @RequestBody PosAccountDto posAccountDto
    ) {
        return ResponseEntity.ok(posAccountService.createOrUpdateAccount(posAccountDto));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<PosAccountEntity>>> getAllAccounts()
    {
        return ResponseEntity.ok(posAccountService.getAllAccounts());
    }

    @GetMapping(path = "by-type-id/{typeId}",
            produces = {"application/json; charset=UTF-8"})
    public ResponseEntity<ApiResponse<List<PosAccountEntity>>> getAllAccountByTypeId(
            @PathVariable int typeId
    ) {
        return ResponseEntity.ok(posAccountService.getAllAccountByAccountTypeId(typeId));
    }

    @GetMapping("{id}")
    public ResponseEntity<ApiResponse<PosAccountEntity>> getAccount(
            @PathVariable int id
    )
    {
        return ResponseEntity.ok(posAccountService.getAccount(id));
    }

}
