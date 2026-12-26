package com.Retail_Billing_Software.demo.Mapper;

import com.Retail_Billing_Software.demo.Domain.USER_ROLE;
import com.Retail_Billing_Software.demo.Entity.Admin;
import com.Retail_Billing_Software.demo.Request.SignUpRequest;
import com.Retail_Billing_Software.demo.Response.AdminDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AdminMapper {

    private final PasswordEncoder passwordEncoder;

    public Admin toEntity(SignUpRequest req){
      return Admin.builder()
                .adminName(req.getFullName())
                .email(req.getEmail())
                .mobile("9302818535")
                .role(USER_ROLE.ROLE_ADMIN)
                .password(passwordEncoder.encode(req.getPassword()))
                .build();
    }

    public AdminDTO toDTO(Admin req){
      return AdminDTO.builder()
                .id(req.getId())
                .adminName(req.getAdminName())
                .email(req.getEmail())
                .mobile(req.getMobile())
                .role(USER_ROLE.ROLE_ADMIN)
                .build();

    }

}
