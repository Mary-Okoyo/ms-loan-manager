package com.example.uhai_pos_api.Components.Product.Controller;


import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Components.Product.Service.ProductService;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/pos/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping(path = "/findByCategory/{categoryId}",produces = {"application/json; charset=UTF-8"})
    public ResponseEntity<ApiResponse> getProductsByCategory(
            @PathVariable("categoryId") int categoryId
    ) {
        return ResponseEntity.ok(productService.getProductsByCategory(categoryId));
    }

    @GetMapping(path = "/featured/findByPosAccountId/{posAccountId}", produces = {"application/json; charset=UTF-8"})
    public ResponseEntity<ApiResponse> getFeaturedProducts(
            @PathVariable("posAccountId") int posAccountId,
            @PageableDefault(size = 15) @ParameterObject Pageable pageable
    ) {
        return ResponseEntity.ok(productService.getFeaturedProducts(posAccountId, pageable));
    }

}
