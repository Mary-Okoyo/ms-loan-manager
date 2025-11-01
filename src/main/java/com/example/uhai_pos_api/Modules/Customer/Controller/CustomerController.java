package com.example.uhai_pos_api.Modules.Customer.Controller;


import com.example.uhai_pos_api.Modules.Customer.Dto.CustomerDto;
import com.example.uhai_pos_api.Modules.Customer.Service.CustomerService;
import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Modules.CustomerType.Mapping.CustomerTypeMappingService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;
    private final CustomerTypeMappingService customerTypeMappingService;
    private final ObjectMapper objectMapper;


    @PostMapping("create-or-update")
    public ResponseEntity<ApiResponse> createOrUpdateCustomer(@RequestBody String jsonPayload) throws Exception {
        // Step 1: Extract the customerType string without binding yet
        JsonNode jsonNode = objectMapper.readTree(jsonPayload);
        String customerType = jsonNode.get("customerType").asText();

        // Step 2: Dynamically map JSON to correct DTO based on DB mapping
        Object dto = customerTypeMappingService.mapJsonToDto(customerType, jsonPayload);

        // Step 3: Pass the mapped DTO to service layer
        boolean isUpdate = jsonNode.get("id") != null;

        return new ResponseEntity<>(customerService.createOrUpdateCustomer((CustomerDto) dto), isUpdate ? HttpStatus.OK : HttpStatus.CREATED);
    }

    @GetMapping(path = "{id}",
            produces = {"application/json; charset=UTF-8"})
    public ResponseEntity<ApiResponse> getCustomerById(
            @PathVariable int id
    ) {
        return ResponseEntity.ok(customerService.getCustomerById(id));
    }

    @GetMapping(path = "by-pos-account-id/{posAccountId}",
            produces = {"application/json; charset=UTF-8"})
    public ResponseEntity<ApiResponse> getCustomerByPosAccntId(
            @PathVariable int posAccountId
    ) {
        return ResponseEntity.ok(customerService.getCustomerByPosAccntId(posAccountId));
    }

    @DeleteMapping(path = "delete/{id}",
            produces = {"application/json; charset=UTF-8"})
    public ResponseEntity<ApiResponse> deleteCustomerById(
            @PathVariable  int id
    ) {
        return ResponseEntity.ok(customerService.deleteCustomerById(id));
    }

    @GetMapping(produces = {"application/json; charset=UTF-8"})
    public ResponseEntity<ApiResponse> searchCustomer(
            @RequestParam String nationalId,
            @RequestParam String memberNo
    ) {
        return ResponseEntity.ok(customerService.searchCustomer(nationalId, memberNo));
    }
}
