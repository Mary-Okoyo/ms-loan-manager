package com.example.uhai_pos_api.Modules.Brand.Entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "brands")
public class BrandEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(columnDefinition = "int(10)", nullable = false)
    private Integer id;

    @Column(length = 191, nullable = false)
    private String title;

    @Column(length = 191)
    private String image;

    @Column(name = "is_active", columnDefinition = "tinyint(1)")
    private Integer isActive;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "pos_accnt_id", columnDefinition = "int(11) default 1", nullable = false)
    private Integer posAccountId;

    @Column(name = "accnt_id", columnDefinition = "int(11) default 1", nullable = false)
    private Integer accountId;

}
