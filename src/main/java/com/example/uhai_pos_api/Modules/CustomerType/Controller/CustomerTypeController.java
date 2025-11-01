package com.example.uhai_pos_api.Modules.CustomerType.Controller;


import com.example.uhai_pos_api.Modules.CustomerType.Service.CustomerTypeService;
import com.example.uhai_pos_api.Helper.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("api/v1/customer-types")
public class CustomerTypeController {

    @Autowired
    private CustomerTypeService customerTypeService;

    @GetMapping(path = "/by-pos-account-type-id/{accountTypeId}")
    public ResponseEntity<ApiResponse> getByAccountType(
        @PathVariable("accountTypeId") Integer accountTypeId
    ) {
        return ResponseEntity.ok(customerTypeService.getByAccountType(accountTypeId));
    }

}
