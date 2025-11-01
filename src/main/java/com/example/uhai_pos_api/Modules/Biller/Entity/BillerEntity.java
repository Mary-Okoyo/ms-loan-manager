package com.example.uhai_pos_api.Modules.Biller.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
@Builder
@DynamicInsert
@DynamicUpdate
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "billers")
public class BillerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(columnDefinition = "int(10)", nullable = false)
    private Integer id;

    @Column(length = 191, nullable = false)
    private String name;

    @Column(length = 191)
    private String image;

    @Column(name = "company_name", length = 191, nullable = false)
    private String companyName;

    @Column(name = "vat_number", length = 191)
    private String vatNumber;

    @Column(length = 191, nullable = false)
    private String email;

    @Column(name = "phone_number", length = 191, nullable = false)
    private String phoneNumber;

    @Column(length = 191, nullable = false)
    private String address;

    @Column(length = 191, nullable = false)
    private String city;

    @Column(length = 191)
    private String state;

    @Column(name = "postal_code", length = 191)
    private String postalCode;

    @Column(length = 191)
    private String country;

    @Column(name = "is_active", columnDefinition = "tinyint(1)")
    private Integer isActive;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "accnt_id", columnDefinition = "int(11) default 1", nullable = false)
    private Integer accountId;

    @Column(name = "pos_accnt_id", columnDefinition = "int(11) default 1", nullable = false)
    private Integer posAccountId;

}
