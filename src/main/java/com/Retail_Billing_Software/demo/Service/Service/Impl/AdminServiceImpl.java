package com.Retail_Billing_Software.demo.Service.Service.Impl;

import com.Retail_Billing_Software.demo.Cofig.JwtProvider;
import com.Retail_Billing_Software.demo.Domain.USER_ROLE;
import com.Retail_Billing_Software.demo.Entity.Admin;
import com.Retail_Billing_Software.demo.Mapper.AdminMapper;
import com.Retail_Billing_Software.demo.Repository.AdminRepository;
import com.Retail_Billing_Software.demo.Request.SignUpRequest;
import com.Retail_Billing_Software.demo.Response.AdminDTO;
import com.Retail_Billing_Software.demo.Service.Service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final AdminRepository adminRepository;
    private final AdminMapper adminMapper;
    private final JwtProvider jwtProvider;


    @Override
    public String createAdmin(SignUpRequest req) {
        Admin admin = adminRepository.findByEmail(req.getEmail());
        if(admin == null){
            Admin Admins = adminMapper.toEntity(req);
            Admin savedUsers = adminRepository.save(Admins);
        }
        List<GrantedAuthority> authorities = new ArrayList<>();
        authorities.add(new SimpleGrantedAuthority(USER_ROLE.ROLE_ADMIN.toString()));

        Authentication authentication = new UsernamePasswordAuthenticationToken(req.getEmail() , null , authorities);
        SecurityContextHolder.getContext().setAuthentication(authentication);
        return jwtProvider.generateToken(authentication);
    }

    @Override
    public List<AdminDTO> readAllAdmin() {
        return adminRepository.findAll()
                .stream()
                .map(adminMapper::toDTO)
                .toList();
    }

}
