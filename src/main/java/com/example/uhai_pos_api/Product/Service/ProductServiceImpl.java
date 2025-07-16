package com.example.uhai_pos_api.Product.Service;


import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Helper.Utils;
import com.example.uhai_pos_api.Product.Entity.ProductEntity;
import com.example.uhai_pos_api.Product.Model.ProductModel;
import com.example.uhai_pos_api.Product.Repository.ProductRepo;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepo productRepo;
    private final Utils utils;

    @Override
    public ApiResponse getProductsByCategory(int categoryId) {
        ApiResponse apiResponse = new ApiResponse();

        List<ProductEntity> productEntityList = productRepo.getCategoryProducts(categoryId);
        List<ProductModel> productModelList = new ArrayList<>();

        if(!productEntityList.isEmpty()) {
            for (ProductEntity entity : productEntityList) {
                ProductModel categoryModel = utils.entityToModelMapper(entity);
                productModelList.add(categoryModel);
            }

            apiResponse.setStatusCode("0");
            apiResponse.setMessage("Products fetched successfully by Category");
            apiResponse.setData(productModelList);
        }else{
            throw new EntityNotFoundException("Products not found for Category");
        }

        return apiResponse;
    }

    @Override
    public ApiResponse getFeaturedProducts(int posAccountId, Pageable pageable) {
        ApiResponse apiResponse = new ApiResponse();

        Page<ProductEntity> productEntityList = productRepo.getFeaturedProducts(posAccountId, pageable);
        List<ProductModel> productModelList = new ArrayList<>();

        if(!productEntityList.isEmpty()) {
            for (ProductEntity entity : productEntityList) {
                ProductModel categoryModel = utils.entityToModelMapper(entity);
                productModelList.add(categoryModel);
            }

            apiResponse.setStatusCode("0");
            apiResponse.setMessage("Featured Products fetched successfully");
            apiResponse.setData(productModelList);
        }else{
            throw new EntityNotFoundException("Featured Products not found");
        }

        return apiResponse;
    }
}
