package com.Retail_Billing_Software.demo.Response;

import com.Retail_Billing_Software.demo.Domain.USER_ROLE;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class AdminDTO {
    private Long id;
    private String adminName;
    private String email;
    private String mobile;
    private USER_ROLE role;
}
