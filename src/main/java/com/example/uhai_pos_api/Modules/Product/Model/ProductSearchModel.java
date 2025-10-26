package com.example.uhai_pos_api.Modules.Product.Model;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ProductSearchModel {

    private Integer id;
    private String name;
    private String code;
        private Double price;
    private String category;
    private String brand;
    private Double stockQuantity;
    private Double stockPrice;
    private Double TaxRate;
    private Integer TaxMethod;
    private Boolean canSell;

}
