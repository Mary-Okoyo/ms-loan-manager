package com.example.uhai_pos_api.AccountType.Controller;

import com.example.uhai_pos_api.AccountType.Entity.PosAccountTypeEntity;
import com.example.uhai_pos_api.AccountType.Service.PosAccountTypeService;
import com.example.uhai_pos_api.Customer.Entity.CustomerEntity;
import com.example.uhai_pos_api.Helper.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/pos/accountType")
public class PosAccountTypeController {
    @Autowired
    private PosAccountTypeService posAccountTypeService;

    @GetMapping(path = "/getAllAcountTypes",
            produces = {"application/json; charset=UTF-8"})
    public ResponseEntity<ApiResponse> getAllAcountTypes(
    ) {
        final ApiResponse posAccountTypeEntityList = posAccountTypeService.getAllAccountTypes();
        return ResponseEntity.ok(posAccountTypeEntityList);
    }
}
