package com.Retail_Billing_Software.demo.Service.Service;

import com.Retail_Billing_Software.demo.Request.SignUpRequest;
import com.Retail_Billing_Software.demo.Response.AdminDTO;

import java.util.List;

public interface AdminService {
    String createAdmin(SignUpRequest req);
    List<AdminDTO> readAllAdmin();

}
