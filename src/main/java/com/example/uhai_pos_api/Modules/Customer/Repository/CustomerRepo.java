package com.example.uhai_pos_api.Modules.Customer.Repository;


import com.example.uhai_pos_api.Modules.Customer.Entity.CustomerEntity;
import com.example.uhai_pos_api.Modules.Sales.Model.InitialSalesCustomers;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepo extends JpaRepository<CustomerEntity, Long> {
    @Query(value = "SELECT c.memberNo FROM customers c " +
            "WHERE c.pos_accnt_id = :posAccntId AND c.Memberno IS NOT NULL " +
            "ORDER BY c.id DESC LIMIT 1",
            nativeQuery = true)
    String findLatestMemberNo(@Param("posAccntId") Integer posAccntId);

    List<CustomerEntity> findCustomerEntitiesByPosAccntIdAndMemberNoIsNull(int posAccntId);


    List<CustomerEntity> findCustomerEntitiesByPosAccntId(int posAccntId);

    List<CustomerEntity> findCustomerEntitiesByPosAccntIdAndMemberNoIsNull(int posAccntId);

    Optional<CustomerEntity> findById(Long id);

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, Long id);

    boolean existsByLocation(String nationalId);

    boolean existsByLocationAndIdNot(String nationalId, Long id);

    Optional<CustomerEntity> getCustomerEntityByLocationOrMemberNo(String nationalId, String memberNo);

    Optional<CustomerEntity> getCustomerEntityByLocation(String nationalId);

    boolean existsByStudentId(String studentId);

    boolean existsByStudentIdAndIdNot(String studentId, Long id);

    boolean existsByKraPin(String kraPin);

    boolean existsByKraPinAndIdNot(String kraPin, Long id);

    @Query("""
        SELECT
            c.id AS id,
            c.name AS name,
            c.phoneNumber AS phoneNumber,
            c.email AS email,
            c.customerGroupId AS customerGroupId,
            c.loyaltyPoints AS loyaltyPoints,
            c.memberNo AS memberNo,
            c.customerType AS customerType,
            cg.name AS customerGroupName,
            cg.percentage AS customerGroupPercentage
        FROM CustomerEntity c
        JOIN CustomerGroupEntity cg ON cg.id = c.customerGroupId
        WHERE c.isActive = 1 AND c.posAccntId = :posAccountId
    """)
    List<InitialSalesCustomers> findActiveCustomersByPosAccountId(@Param("posAccountId") Integer posAccntId);

//    @Query("""
//        SELECT c FROM CustomerEntity c
//        LEFT JOIN FETCH c.customerGroup
//        WHERE c.id = :customerId
//    """)
//    Optional<CustomerEntity> findCustomerWithGroup(@Param("customerId") Long customerId);

//    @Query("""
//       SELECT c FROM CustomerEntity c
//       LEFT JOIN FETCH c.customerGroup
//       LEFT JOIN FETCH c.deposits
//       WHERE c.id = :id AND c.posAccntId = :posAccntId
//    """)
//    Optional<CustomerEntity> findCustomerWithGroupAndDeposits(
//            Long id,
//            Integer posAccntId
//    );


}
