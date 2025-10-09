package com.example.uhai_pos_api.Modules.PaymentMethod.Service;

import com.example.uhai_pos_api.Modules.PaymentMethod.Model.PaymentMethodModel;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PaymentServiceImpl implements PaymentService{
    
    /**
     * Static list of payment methods.
     * @return immutable list of PaymentMethodModel
     */
    @Cacheable(value = "paymentMethods")
    public List<PaymentMethodModel> getPaymentMethods() {
        return List.of(
                new PaymentMethodModel("Cash", "Cash"),
                new PaymentMethodModel("Mpesa", "M-Pesa"),
                new PaymentMethodModel("Credit Card", "Credit Card"),
                new PaymentMethodModel("Deposit", "Customer Deposit"),
                new PaymentMethodModel("Gift Card", "Gift Card")
        );
    }
    
}
