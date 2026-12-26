package com.Retail_Billing_Software.demo.Repository;

import com.Retail_Billing_Software.demo.Entity.Items;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ItemsRepository extends JpaRepository<Items , Long> {

    Optional<Items> findByItemId(String id);
void deleteByItemId(String itemId);
    long countByCategory_CategoryId(String categoryId);

}
