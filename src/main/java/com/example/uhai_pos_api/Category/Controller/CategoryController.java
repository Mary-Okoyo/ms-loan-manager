package com.example.uhai_pos_api.Category.Controller;


import com.example.uhai_pos_api.Category.Service.CategoryService;
import com.example.uhai_pos_api.Customer.Dto.CustomerDto;
import com.example.uhai_pos_api.Customer.Service.CustomerService;
import com.example.uhai_pos_api.Helper.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/pos/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping(path = "/getCategoryByPosAccountId", produces = {"application/json; charset=UTF-8"})
    public ResponseEntity<ApiResponse> getCustomerById(
            @RequestParam("posAccountId") int posAccountId
    ) {
        return ResponseEntity.ok(categoryService.getCategories(posAccountId));
    }

}
