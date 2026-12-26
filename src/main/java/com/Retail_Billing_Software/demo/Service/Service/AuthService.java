package com.Retail_Billing_Software.demo.Service.Service;

import com.Retail_Billing_Software.demo.Entity.User;
import com.Retail_Billing_Software.demo.Request.LoginRequest;
import com.Retail_Billing_Software.demo.Request.SignUpRequest;
import com.Retail_Billing_Software.demo.Response.AuthResponse;
import com.Retail_Billing_Software.demo.Response.UserDTO;

import java.util.List;

public interface AuthService {

String createUser(SignUpRequest req);
AuthResponse login(LoginRequest req);
List<UserDTO> getAllUsers();
void deleteUser( Long id);
}
