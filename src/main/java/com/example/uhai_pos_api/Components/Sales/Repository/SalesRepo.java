package com.example.uhai_pos_api.Components.Sales.Repository;


import com.example.uhai_pos_api.Components.Sales.Dto.LoyaltyIntPoints;
import com.example.uhai_pos_api.Components.Sales.Entity.SalesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface SalesRepo extends JpaRepository<SalesEntity, Integer> {

    @Query("""
            SELECT
                se.id as saleId,
                ce.location AS nationalId,
                se.posAccountId AS groupId,
                (pe.price * pse.quantity) - (pe.cost * pse.quantity) AS points
            FROM SalesEntity se
                     JOIN CustomerEntity ce ON se.customerId = ce.id
                     JOIN ProductSalesEntity pse ON se.id = pse.saleId
                     JOIN ProductEntity pe ON pse.productId = pe.id
            WHERE se.posAccountId = 1
              AND ce.posAccntId = 1
              AND pe.posAccountId = 1
              AND se.posted = 0
            ORDER BY se.customerId, pe.name
            LIMIT 2000""")
    List<LoyaltyIntPoints> getUnPostedLoyaltyPoints();

    @Modifying
    @Query("UPDATE SalesEntity SET posted = 1 WHERE id in (:saleIds)")
    @Transactional
    void updatePostedSales(@Param("saleIds") List<Integer> saleIds);

}
