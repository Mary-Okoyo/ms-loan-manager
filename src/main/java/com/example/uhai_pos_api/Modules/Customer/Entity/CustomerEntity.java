package com.example.uhai_pos_api.Modules.Customer.Entity;

import com.example.uhai_pos_api.Modules.CustomerGroup.Entity.CustomerGroupEntity;
import com.example.uhai_pos_api.Modules.Deposit.Entity.DepositEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "customers")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CustomerEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "customer_group_id")
    private Integer customerGroupId;

    @Column(name = "user_id")
    private Integer userId;

    @Column(name = "name")
    private String name;

    @Column(name = "student_id")
    private String studentId;

    @Column(name = "company_name")
    private String companyName;

    @Column(name = "alternate_phone")
    private String alternatePhone;

    @Column(name = "email")
    private String email;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Column(name = "aaaaaaaa")
    private String aaaaaaaa;

    @Column(name = "tax_no")
    private String taxNo;

    @Column(name = "address")
    private String address;

    @Column(name = "city")
    private String city;

    @Column(name = "state")
    private String state;

    @Column(name = "campus")
    private String campus;

    @Column(name = "year_of_study")
    private Integer yearOfStudy;

    @Column(name = "programme")
    private String programme;

    @Column(name = "postal_code")
    private String postalCode;

    @Column(name = "country")
    private String country;

    @Column(name = "points")
    private Double points;

    @Column(name = "deposit")
    private Double deposit;

    @Column(name = "expense")
    private Double expense;

    @Column(name = "is_active")
    private Integer isActive;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "ecom")
    private String ecom;

    @Column(name = "dsf")
    private String dsf;

    @Column(name = "arabic_name")
    private String arabicName;

    @Column(name = "admin")
    private String admin;

    @Column(name = "franchise_location")
    private String franchiseLocation;

    @Column(name = "customer_type")
    private String customerType;

    @Column(name = "customer_assigned_to")
    private String customerAssignedTo;

    @Column(name = "assigned")
    private String assigned;

    @Column(name = "district")
    private String district;

    @Column(name = "Location")
    private String location;

    @Column(name = "origin")
    private String origin;

    @Column(name = "nationality")
    private String nationality;

    @Column(name = "sub_county")
    private String subCounty;

    @Column(name = "ward")
    private String ward;

    @Column(name = "sublocation")
    private String sublocation;

    @Column(name = "village")
    private String village;

    @Column(name = "next_of_kin")
    private String nextOfKin;

    @Column(name = "Memberno")
    private String memberNo;

    @Column(name = "next_of_kin_mobile")
    private String nextOfKinMobile;

    @Column(name = "next_of_kin_relationship")
    private String nextOfKinRelationship;

    @Column(name = "LoyaltyPoints")
    private Integer loyaltyPoints;

    @Column(name = "INPL")
    private Integer inpl;

    @Column(name = "inpl_updated")
    private Boolean inplUpdated;

    @Column(name = "Total_INPL")
    private Double totalInpl;

    @Column(name = "pos_accnt_id")
    private Integer posAccntId ;

    @Column(name = "kra_pin")
    private String kraPin;

    @Column(name = "village_elder_name")
    private String villageElderName;

    @Column(name = "village_elder_mobile_number")
    private String villageElderMobileNumber;

    @Column(name = "assistant_chief_name")
    private String assistantChiefName;

    @Column(name = "assistant_chief_mobile_number")
    private String assistantChiefMobileNumber;

    @Column(name = "village_health_promoter_name")
    private String villageHealthPromoterName;

    @Column(name = "village_health_promoter_mobile_number")
    private String villageHealthPromoterMobileNumber;

    @Column(name = "preferred_sub_location_hospital")
    private String preferredSubLocationHospital;

    @Column(name = "agree_to_terms", columnDefinition = "tinyint(1) default 0")
    private boolean agreeToTerms;

    @Column(name = "posted", columnDefinition = "tinyint(1) default 0")
    private boolean posted;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "customer_group_id")
//    private CustomerGroupEntity customerGroup;

    @OneToMany(mappedBy = "customer", fetch = FetchType.LAZY)
    private List<DepositEntity> deposits;

}
