package com.example.uhai_pos_api.Category.Model;


import lombok.*;

@Getter
@Setter
public class CategoryModel {

    private Integer id;
    private String name;
    private String image;
    private Integer parentId;
    private Boolean isActive;
    private Integer woocommerceCategoryId;
    private Integer syncDisable;
    private Integer accountId;
    private Integer posAccountId;

}
