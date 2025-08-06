package com.example.uhai_pos_api.Components.Category.Model;


import lombok.*;

@Getter
@Setter
public class CategoryModel {

    private Integer id;
    private String name;
    private String image;
    private Integer parentId;
    private Boolean active;
    private Integer woocommerceCategoryId;
    private Integer syncDisable;
    private Integer accountId;
    private Integer posAccountId;

}
