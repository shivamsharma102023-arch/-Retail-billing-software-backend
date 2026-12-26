package com.Retail_Billing_Software.demo.Response;

import com.Retail_Billing_Software.demo.Domain.USER_ROLE;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserDTO {
    private Long id;
    private String fullName;
    private String email;
    private String mobile;
    private USER_ROLE role;
}
