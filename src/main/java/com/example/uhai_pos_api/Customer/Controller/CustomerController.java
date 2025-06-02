package com.example.uhai_pos_api.Customer.Controller;

import com.example.uhai_pos_api.Customer.Dto.CustomerDto;
import com.example.uhai_pos_api.Customer.Dto.StudentDto;
import com.example.uhai_pos_api.Customer.Service.CustomerService;
import com.example.uhai_pos_api.Helper.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/pos/customer")
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    @PostMapping("/createOrUpdateCustomer")
    public ApiResponse createCustomer(@RequestBody CustomerDto customerDto) {
        return customerService.createOrUpdateCustomer(customerDto);
    }

    @GetMapping(path = "/getCustomerById",
            produces = {"application/json; charset=UTF-8"})
    public ResponseEntity<ApiResponse> getCustomerById(
            @RequestParam("id")int id
    ) {
        System.out.println("id "+id);
        final ApiResponse customerEntity = customerService.getCustomerById(id);
        return ResponseEntity.ok(customerEntity);
    }

    @GetMapping(path = "/getCustomerByPosAccntId",
            produces = {"application/json; charset=UTF-8"})
    public ResponseEntity<ApiResponse> getCustomerByPosAccntId(
            @RequestParam("posAccntId")int posAccntId
    ) {
        System.out.println("posAccntId "+posAccntId);
        final ApiResponse customerEntity = customerService.getCustomerByPosAccntId(posAccntId);
        return ResponseEntity.ok(customerEntity);
    }
    @GetMapping(path = "/deleteCustomerById",
            produces = {"application/json; charset=UTF-8"})
    public ResponseEntity<ApiResponse> deleteCustomerById(
            @RequestParam("id")int id
    ) {
        System.out.println("id "+id);
        final ApiResponse customerEntity = customerService.deleteCustomerById(id);
        return ResponseEntity.ok(customerEntity);
    }
    @GetMapping(path = "/searchCustomer",
            produces = {"application/json; charset=UTF-8"})
    public ResponseEntity<ApiResponse> searchCustomer(
            @RequestParam(required = false) String nationalId,
            @RequestParam(required = false) String memberNo
    ) {
        System.out.println("nationalId "+nationalId+" memberNo "+memberNo);
        final ApiResponse customerEntity = customerService.searchCustomer(nationalId, memberNo);
        return ResponseEntity.ok(customerEntity);
    }
}
