package com.Retail_Billing_Software.demo.Mapper;

import com.Retail_Billing_Software.demo.Domain.USER_ROLE;
import com.Retail_Billing_Software.demo.Entity.User;
import com.Retail_Billing_Software.demo.Repository.UserRepository;
import com.Retail_Billing_Software.demo.Request.LoginRequest;
import com.Retail_Billing_Software.demo.Request.SignUpRequest;
import com.Retail_Billing_Software.demo.Response.AuthResponse;
import com.Retail_Billing_Software.demo.Response.UserDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserMapper {
    private final PasswordEncoder passwordEncoder;

    public User toEntity(SignUpRequest req){

      return User.builder()
                .fullName(req.getFullName())
                .email(req.getEmail())
                .mobile("9669725972")
                .role(USER_ROLE.ROLE_CUSTOMER)
                .password(passwordEncoder.encode(req.getPassword()))
                .build();
    }

    public UserDTO toDTO(User req){
        return UserDTO.builder()
                .id(req.getId())
                .fullName(req.getFullName())
                .email(req.getEmail())
                .mobile((req.getMobile()))
                .role(req.getRole())
                .build();
    }

}
