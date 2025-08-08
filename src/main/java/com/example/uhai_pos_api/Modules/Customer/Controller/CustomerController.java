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
@RequestMapping("/pos/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;
    private final CustomerTypeMappingService customerTypeMappingService;
    private final ObjectMapper objectMapper;


    @PostMapping("/createOrUpdateCustomer")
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
