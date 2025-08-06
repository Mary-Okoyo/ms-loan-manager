package com.example.uhai_pos_api.Components.Product.Model;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductModel {

    private Integer id;
    private String name;
    private String code;
    private String image;
    private Integer isVariant;

}
