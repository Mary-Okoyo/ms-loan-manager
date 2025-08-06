package com.example.uhai_pos_api.Components.Category.Entity;


import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "categories")
@Builder
@DynamicInsert
@DynamicUpdate
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CategoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(columnDefinition = "int(10) unsigned", nullable = false)
    private Integer id;

    @Column(length = 191, nullable = false)
    private String name;

    @Column(length = 191)
    private String image;

    @Column(name = "parent_id", columnDefinition = "int(11)")
    private Integer parentId;

    @Column(name = "is_active", columnDefinition = "tinyint(1)")
    private Boolean active;

    @Column(name = "woocommerce_category_id", columnDefinition = "int(11)")
    private Integer woocommerceCategoryId;

    @Column(name = "is_sync_disable", columnDefinition = "tinyint(4)")
    private Integer syncDisable;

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
