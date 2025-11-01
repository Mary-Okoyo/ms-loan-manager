package com.example.uhai_pos_api.Modules.Product.Controller;


import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Modules.Product.Service.ProductService;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("api/v1/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping(produces = {"application/json; charset=UTF-8"})
    public ResponseEntity<ApiResponse> getProductsByCategory(
            @RequestParam("categoryId") int categoryId
    ) {
        return ResponseEntity.ok(productService.getProductsByCategory(categoryId));
    }

    @GetMapping(path = "featured", produces = {"application/json; charset=UTF-8"})
    public ResponseEntity<ApiResponse> getFeaturedProducts(
            @RequestParam("posAccountId") int posAccountId,
            @PageableDefault(size = 15) @ParameterObject Pageable pageable
    ) {
        return ResponseEntity.ok(productService.getFeaturedProducts(posAccountId, pageable));
    }

}
