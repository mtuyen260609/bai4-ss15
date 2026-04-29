package com.example.bai4ss15.repository;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    long countByCategoryAndStatus(String category, String status);

    @Modifying
    @Transactional
    @Query("""
        UPDATE Product p
        SET p.price = p.price - (p.price * :discount / 100)
        WHERE p.category = :category
        AND p.status = 'ACTIVE'
    """)
    int updatePriceByCategory(
            @Param("category") String category,
            @Param("discount") double discount
    );
}
