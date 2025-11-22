package com.example.uhai_pos_api.Modules.Sales.Model;

import java.math.BigDecimal;

public interface InitialSalesProducts {

    Long getId();
    String getName();
    String getCode();
    String getEmail();
    BigDecimal getPrice();
    BigDecimal getCost();
    String getType();
    Integer getCategoryId();
    Integer getBrandId();
    String getBrandTitle();
    Integer getTaxId();
    String getTaxName();
    Double getTaxRate();
    String getTaxMethod();
    Integer getIsVariant();
    BigDecimal getAlertQuantity();
    Double warehouseQuantity();
    Double warehousePrice();

}
