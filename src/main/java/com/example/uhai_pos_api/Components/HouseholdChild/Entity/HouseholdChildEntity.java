package com.example.uhai_pos_api.Components.HouseholdChild.Entity;

import com.example.uhai_pos_api.Components.Customer.Entity.CustomerEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Table(name = "pos_household_children")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class HouseholdChildEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name")
    private String fullName;

    @Column(name = "dob")
    private LocalDate dob;

    @Column(name = "grade")
    private String grade;

    @Column(name = "pos_accnt_id")
    private Integer posAccntId;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "customer_id", nullable = false)
    private CustomerEntity customerEntity;

}
