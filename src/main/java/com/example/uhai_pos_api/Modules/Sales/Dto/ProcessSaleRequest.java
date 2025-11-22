package com.example.uhai_pos_api.Modules.Sales.Dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProcessSaleRequest {

    @NotNull(message = "Customer Id is required")
    @Min(value = 1, message = "Customer Id must be greater than 0")
    private Long customerId;

    @NotNull(message = "Warehouse Id is required")
    @Min(value = 1, message = "Warehouse Id must be greater than 0")
    private Integer warehouseId;

    @NotNull(message = "Biller Id is required")
    @Min(value = 1, message = "Biller Id must be greater than 0")
    private Integer billerId;

    @NotNull(message = "Payment Method is required")
    @Pattern(
            regexp = "Cash|Mpesa|Credit Card|Deposit|Gift Card",
            message = "Payment method must be one of: Cash, Mpesa, Credit Card, Deposit, Gift Card"
    )
    private String paymentMethod;

    @NotBlank(message = "Paid Amount is required")
    @Min(value = 0, message = "Paid Amount must be at least 0")
    private Double paidAmount;

    @NotEmpty(message = "Cart items are required and cannot be empty")
    @Size(min = 1, message = "At least one cart item is required")
    @Valid
    private List<CartItemRequest> cartItems;

    @NotBlank(message = "Reference No is required")
    private String referenceNo;

}
