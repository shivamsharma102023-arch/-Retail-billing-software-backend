package com.Retail_Billing_Software.demo.Controller;

import com.Retail_Billing_Software.demo.Domain.USER_ROLE;
import com.Retail_Billing_Software.demo.Entity.User;
import com.Retail_Billing_Software.demo.Request.LoginRequest;
import com.Retail_Billing_Software.demo.Request.SignUpRequest;
import com.Retail_Billing_Software.demo.Response.AuthResponse;
import com.Retail_Billing_Software.demo.Response.UserDTO;
import com.Retail_Billing_Software.demo.Service.Service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> createUser(@RequestBody SignUpRequest req){

        String jwt = authService.createUser(req);
        AuthResponse res = new AuthResponse();
        res.setJwt(jwt);
        res.setMessage("Registration Success");
        res.setRole(USER_ROLE.ROLE_CUSTOMER);

        return ResponseEntity.ok(res);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest req){
        AuthResponse authResponse = authService.login(req);

        return ResponseEntity.ok(authResponse);
    }

    @GetMapping("/users")
    public ResponseEntity<?> getAllUser(){

        List<UserDTO> users = authService.getAllUsers();

        return ResponseEntity.ok(users);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        authService.deleteUser(id);
      return ResponseEntity.ok("User Delete Successfully");
    }


}
