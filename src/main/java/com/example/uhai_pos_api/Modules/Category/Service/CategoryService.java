package com.example.uhai_pos_api.Modules.Category.Service;


import com.example.uhai_pos_api.Helper.ApiResponse;

public interface CategoryService {
    ApiResponse getCategories(int posAccountId);
}
