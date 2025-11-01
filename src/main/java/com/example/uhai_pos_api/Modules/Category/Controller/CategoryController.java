package com.example.uhai_pos_api.Modules.Category.Controller;


import com.example.uhai_pos_api.Modules.Category.Service.CategoryService;
import com.example.uhai_pos_api.Helper.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("api/v1/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping(produces = {"application/json; charset=UTF-8"})
    public ResponseEntity<ApiResponse> getCategoriesByPosAccountId(
            @RequestParam int posAccountId
    ) {
        return ResponseEntity.ok(categoryService.getCategories(posAccountId));
    }

}
