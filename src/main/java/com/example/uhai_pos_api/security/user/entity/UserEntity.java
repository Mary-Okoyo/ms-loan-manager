package com.example.uhai_pos_api.Security.user.entity;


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
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(columnDefinition = "int(10)", nullable = false)
    private Integer id;

    @Column(length = 191, nullable = false)
    private String name;

    @Column(length = 191, nullable = false)
    private String email;

    @Column(name = "national_id", length = 30)
    private String nationalId;

    @Column(length = 191, nullable = false)
    private String password;

    @Column(name = "remember_token", length = 191, nullable = false)
    private String rememberToken;

    @Column(length = 191, nullable = false)
    private String phone;

    @Column(name = "company_name", length = 191, nullable = false)
    private String companyName;

    @Column(name = "role_id", columnDefinition = "int(11)", nullable = false)
    private Integer roleId;

    @Column(name = "biller_id", columnDefinition = "int(11)")
    private Integer billerId;

    @Column(name = "warehouse_id", columnDefinition = "int(11)")
    private Integer warehouseId;

    @Column(name = "is_active", columnDefinition = "tinyint(1)", nullable = false)
    private Integer isActive;

    @Column(name = "is_deleted", columnDefinition = "tinyint(1)", nullable = false)
    private Integer isDeleted;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "pos_accnt_id", columnDefinition = "int(11) default 1", nullable = false)
    private Integer posAccountId;
}
