//package com.example.uhai_pos_api.security.user.model;
//
//import com.example.uhai_pos_api.security.common.BaseEntity;
//import com.fasterxml.jackson.annotation.JsonBackReference;
//import jakarta.persistence.*;
//import lombok.*;
//import java.util.Date;
//
//@Entity
//@NoArgsConstructor
//@AllArgsConstructor
//@Getter
//@Setter
//@Builder
//public class ForgotPassword extends BaseEntity {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer fpid;
//
//    @Column(nullable = false)
//    private Integer otp;
//
//    @Column(nullable = false)
//    private Date expirationTime;
//
//    @OneToOne
//    @JoinColumn(name = "user_id") // Specify the foreign key column
//    @JsonBackReference // Add this annotation
//    private User user;
//
//
//}