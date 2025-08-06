package com.example.uhai_pos_api.Components.Category.Service;


import com.example.uhai_pos_api.Components.Category.Entity.CategoryEntity;
import com.example.uhai_pos_api.Components.Category.Model.CategoryModel;
import com.example.uhai_pos_api.Components.Category.Repository.CategoryRepo;
import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Helper.Utils;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepo categoryRepo;
    private final Utils utils;

    @Override
    public ApiResponse getCategories(int posAccountId) {
        ApiResponse apiResponse = new ApiResponse();

        List<CategoryEntity> categoryEntityList = categoryRepo.searchByActiveAndPosAccountIdAndNameNot(true, posAccountId, "Raw Materials");
        List<CategoryModel> categoryModelList = new ArrayList<>();

        if(!categoryEntityList.isEmpty()) {
            for (CategoryEntity entity : categoryEntityList) {
                CategoryModel categoryModel = utils.entityToModelMapper(entity);
                categoryModelList.add(categoryModel);
            }

            apiResponse.setStatusCode("0");
            apiResponse.setMessage("Categories fetched successfully by Pos Account Id");
            apiResponse.setData(categoryModelList);
        }else{
            throw new EntityNotFoundException("Categories not found for Pos Account");
        }

        return apiResponse;
    }
}
