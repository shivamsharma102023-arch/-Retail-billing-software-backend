package com.Retail_Billing_Software.demo.Controller;

import com.Retail_Billing_Software.demo.Domain.USER_ROLE;
import com.Retail_Billing_Software.demo.Request.LoginRequest;
import com.Retail_Billing_Software.demo.Request.SignUpRequest;
import com.Retail_Billing_Software.demo.Response.AdminDTO;
import com.Retail_Billing_Software.demo.Response.AuthResponse;
import com.Retail_Billing_Software.demo.Service.Service.AdminService;
import com.Retail_Billing_Software.demo.Service.Service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AdminController {

    private final AdminService adminService;
    private final AuthService authService;

    @PostMapping("/signups")
    public ResponseEntity<AuthResponse> createAdmin(@RequestBody SignUpRequest req){
        String jwt = adminService.createAdmin(req);
        AuthResponse auth = new AuthResponse();
        auth.setJwt(jwt);
        auth.setMessage("Admin Created Successfully");
        auth.setRole(USER_ROLE.ROLE_ADMIN);

        return ResponseEntity.ok(auth);
    }

    @PostMapping("/logins")
    public ResponseEntity<AuthResponse> Login(@RequestBody LoginRequest req){

        req.setEmail("admin_" + req.getEmail());
        AuthResponse response = authService.login(req);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/admins")
    public ResponseEntity<?> readAllAdmin(){
        List<AdminDTO> admins = adminService.readAllAdmin();
        return ResponseEntity.ok(admins);
    }



}
