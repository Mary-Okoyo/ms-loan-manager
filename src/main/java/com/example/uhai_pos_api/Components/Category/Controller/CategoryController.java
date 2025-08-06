package com.example.uhai_pos_api.Components.Category.Controller;


import com.example.uhai_pos_api.Components.Category.Service.CategoryService;
import com.example.uhai_pos_api.Helper.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/pos/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping(path = "/findByPosAccountId/{posAccountId}", produces = {"application/json; charset=UTF-8"})
    public ResponseEntity<ApiResponse> getCategoriesByPosAccountId(
            @PathVariable("posAccountId") int posAccountId
    ) {
        return ResponseEntity.ok(categoryService.getCategories(posAccountId));
    }

}
