package com.example.uhai_pos_api.Components.Product.Service;


import com.example.uhai_pos_api.Helper.ApiResponse;
import org.springframework.data.domain.Pageable;

public interface ProductService {
    ApiResponse getProductsByCategory(int categoryId);

    ApiResponse getFeaturedProducts(int posAccountId, Pageable pageable);
}
