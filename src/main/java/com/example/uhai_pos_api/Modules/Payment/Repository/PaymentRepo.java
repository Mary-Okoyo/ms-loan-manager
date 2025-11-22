package com.example.uhai_pos_api.Modules.Payment.Repository;


import com.example.uhai_pos_api.Modules.Payment.Entity.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepo extends JpaRepository<PaymentEntity, Integer> {
}
