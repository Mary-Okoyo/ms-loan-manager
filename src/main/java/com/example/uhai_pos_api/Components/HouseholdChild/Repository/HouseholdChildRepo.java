package com.example.uhai_pos_api.Components.HouseholdChild.Repository;

import com.example.uhai_pos_api.Components.HouseholdChild.Entity.HouseholdChildEntity;
import com.example.uhai_pos_api.Components.Customer.Entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;

@Repository
public interface HouseholdChildRepo extends JpaRepository<HouseholdChildEntity, Long> {
    List<HouseholdChildEntity> findByCustomerEntity(CustomerEntity customerEntity);

    List<HouseholdChildEntity> findByIdIn(Collection<Long> ids);

    @Modifying
    @Transactional
    void deleteByIdIn(Collection<Long> id);

    List<HouseholdChildEntity> findByPosAccntId(Integer posAccntId);

    List<HouseholdChildEntity> searchByCustomerEntity_Location(String parentNationalId);
}
