package com.example.uhai_pos_api.Sales.Repository;


import com.example.uhai_pos_api.Sales.Dto.LoyaltyPoints;
import com.example.uhai_pos_api.Sales.Entity.SalesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface SalesRepo extends JpaRepository<SalesEntity, Integer> {

//   @Query("SELECT\n" +
//           "    sales.customer_id,\n" +
//           "    customers.name AS customer_name,\n" +
//           "    products.name AS product_name,\n" +
//           "    (products.price * product_sales.qty) - (products.cost * product_sales.qty) AS product_profit\n" +
//           "FROM sales\n" +
//           "         JOIN customers ON sales.customer_id = customers.id\n" +
//           "         JOIN product_sales ON sales.id = product_sales.sale_id\n" +
//           "         JOIN products ON product_sales.product_id = products.id\n" +
//           "WHERE sales.pos_accnt_id = 1\n" +
//           "  AND customers.pos_accnt_id = 1\n" +
//           "  AND products.pos_accnt_id = 1\n" +
//           "ORDER BY sales.customer_id, products.name")
//    List<LoyaltyPoints> getUnPostedLoyaltyPoints();

    @Query("""
            SELECT
                se.id as saleId,
                se.customerId AS customerId,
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
    List<LoyaltyPoints> getUnPostedLoyaltyPoints();

    @Modifying
    @Query("UPDATE SalesEntity SET posted = 1 WHERE id in (:saleIds)")
    @Transactional
    void updatePostedSales(@Param("saleIds") List<Integer> saleIds);

}
