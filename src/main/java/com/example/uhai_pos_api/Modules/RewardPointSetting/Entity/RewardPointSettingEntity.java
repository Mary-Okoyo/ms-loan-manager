package com.example.uhai_pos_api.Modules.RewardPointSetting.Entity;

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
@Table(name = "reward_point_settings")
public class RewardPointSettingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(columnDefinition = "bigint(10)", nullable = false)
    private Long id;

    @Column(name = "per_point_amount", nullable = false)
    private Double perPointAmount;

    @Column(name = "minimum_amount", nullable = false)
    private Double minimumAmount;

    @Column(columnDefinition = "int(11)")
    private Integer duration;

    @Column(length = 191)
    private String type;

    @Column(name = "is_active", columnDefinition = "tinyint(1)", nullable = false)
    private Integer isActive;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "pos_accnt_id", columnDefinition = "int(11) default 1", nullable = false)
    private Integer posAccountId;

}
