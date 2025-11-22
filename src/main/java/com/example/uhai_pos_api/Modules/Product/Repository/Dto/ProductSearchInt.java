package com.example.uhai_pos_api.Modules.Product.Repository.Dto;


public interface ProductSearchInt {

    Integer getId();
    String getName();
    String getCode();
    Double getPrice();
    Integer getTaxMethod();
    String getCategoryName();
    String getBrandTitle();
    Double getTaxRate();
    Double getStockQuantity();
    Double getStockPrice();

}
