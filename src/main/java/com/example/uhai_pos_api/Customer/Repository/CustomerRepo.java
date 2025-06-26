package com.example.uhai_pos_api.Customer.Repository;


import com.example.uhai_pos_api.Customer.Entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepo extends JpaRepository<CustomerEntity, Long> {
    @Query("SELECT c.memberNo FROM CustomerEntity c" +
            " WHERE c.posAccntId=:posAccntId " +
            "and c.memberNo IS NOT NULL ORDER BY c.id DESC LIMIT 1")
    String findLatestMemberNo(@Param("posAccntId") Integer posAccntId);

    List<CustomerEntity> findCustomerEntitiesByPosAccntId(int posAccntId);

    Optional<CustomerEntity> findById(Long id);

    boolean existsByEmail(String email);

    boolean existsByCountry(String studentId);

    boolean existsByLocation(String nationalId);

    Optional<CustomerEntity> getCustomerEntityByLocationOrMemberNo(String nationalId, String memberNo);

    Optional<CustomerEntity> getCustomerEntityByLocation(String nationalId);
}
