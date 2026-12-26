package com.Retail_Billing_Software.demo.Service.Service.Impl;

import com.Retail_Billing_Software.demo.Domain.USER_ROLE;
import com.Retail_Billing_Software.demo.Entity.Admin;
import com.Retail_Billing_Software.demo.Entity.User;
import com.Retail_Billing_Software.demo.Repository.AdminRepository;
import com.Retail_Billing_Software.demo.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class CustomUserServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;
    private final AdminRepository adminRepository;
    private static final String Admin_PRIFIX="admin_";

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        if(username.startsWith(Admin_PRIFIX)){
            String actualUsername= username.substring(Admin_PRIFIX.length());
            Admin admin = adminRepository.findByEmail(actualUsername);
            if(admin!=null){
                return buildUserDetails(admin.getEmail() , admin.getPassword(),admin.getRole());
            }
        }else{
            User user = userRepository.findByEmail(username);
            if(user!=null){
                return buildUserDetails(user.getEmail(),user.getPassword(),user.getRole());
            }
        }
        throw new UsernameNotFoundException("user or seller not found with email -"+username);
    }

    private UserDetails buildUserDetails(String email, String password, USER_ROLE role) {
        if(role==null) role=USER_ROLE.ROLE_CUSTOMER;
        List<GrantedAuthority> authorityList = new ArrayList<>();
        authorityList.add(new SimpleGrantedAuthority(role.toString()));
        return new org.springframework.security.core.userdetails.User(
                email,
                password,authorityList
        );
    }
}
