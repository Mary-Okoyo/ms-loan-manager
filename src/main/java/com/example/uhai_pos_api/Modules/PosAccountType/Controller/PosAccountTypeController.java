package com.example.uhai_pos_api.Modules.PosAccountType.Controller;

import com.example.uhai_pos_api.Modules.PosAccountType.Service.PosAccountTypeService;
import com.example.uhai_pos_api.Helper.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("api/v1/pos-account-types")
public class PosAccountTypeController {

    @Autowired
    private PosAccountTypeService posAccountTypeService;

    @GetMapping
    public ResponseEntity<ApiResponse> getAllAccountTypes(
    ) {
        return ResponseEntity.ok(posAccountTypeService.getAllAccountTypes());
    }

}
