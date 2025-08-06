package com.example.uhai_pos_api.Components.Customer.Controller;


import com.example.uhai_pos_api.Components.Customer.Dto.CustomerDto;
import com.example.uhai_pos_api.Components.Customer.Service.CustomerService;
import com.example.uhai_pos_api.Helper.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/pos/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping("/createOrUpdateCustomer")
    public ResponseEntity<ApiResponse> createOrUpdateCustomer(@RequestBody @Valid CustomerDto dto) {
        boolean isUpdate = dto.getId() != null;

        return new ResponseEntity<>(customerService.createOrUpdateCustomer(dto), isUpdate ? HttpStatus.OK : HttpStatus.CREATED);
    }

    @GetMapping(path = "/getCustomerById",
            produces = {"application/json; charset=UTF-8"})
    public ResponseEntity<ApiResponse> getCustomerById(
            @RequestParam("id")int id
    ) {
        return ResponseEntity.ok(customerService.getCustomerById(id));
    }

    @GetMapping(path = "/getCustomerByPosAccntId",
            produces = {"application/json; charset=UTF-8"})
    public ResponseEntity<ApiResponse> getCustomerByPosAccntId(
            @RequestParam("posAccntId")int posAccntId
    ) {
        return ResponseEntity.ok(customerService.getCustomerByPosAccntId(posAccntId));
    }
    @GetMapping(path = "/deleteCustomerById",
            produces = {"application/json; charset=UTF-8"})
    public ResponseEntity<ApiResponse> deleteCustomerById(
            @RequestParam("id")int id
    ) {
        return ResponseEntity.ok(customerService.deleteCustomerById(id));
    }
    @GetMapping(path = "/searchCustomer",
            produces = {"application/json; charset=UTF-8"})
    public ResponseEntity<ApiResponse> searchCustomer(
            @RequestParam String nationalId,
            @RequestParam String memberNo
    ) {
        return ResponseEntity.ok(customerService.searchCustomer(nationalId, memberNo));
    }
}
