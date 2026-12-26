package com.Retail_Billing_Software.demo.Repository;

import com.Retail_Billing_Software.demo.Entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin , Long> {
Admin findByEmail(String email);
}
