package com.Retail_Billing_Software.demo.Repository;

import com.Retail_Billing_Software.demo.Entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<CategoryEntity , Long> {
    void deleteByCategoryId(String categoryId);
    Optional<CategoryEntity> findByCategoryId(String categoryId);
}
