package com.pezesha.loanmanager.entity;


import com.pezesha.loanmanager.common.Status;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "chart_of_accounts_sub_categories")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountSubCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "category_id", nullable = false)
    private Integer categoryId;

    @Column(name = "sub_category_name", nullable = false, length = 50)
    private String subCategoryName;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private Status status;

}

