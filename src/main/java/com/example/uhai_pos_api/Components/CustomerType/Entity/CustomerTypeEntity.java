package com.example.uhai_pos_api.Components.CustomerType.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "customer_types")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CustomerTypeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "pos_account_type_id", nullable = false)
    private Integer accountType;

}
