package com.example.uhai_pos_api.Modules.PaymentMethod.Service;


import com.example.uhai_pos_api.Modules.PaymentMethod.Model.PaymentMethodModel;
import java.util.List;

public interface PaymentService {
    List<PaymentMethodModel> getPaymentMethods();
}
