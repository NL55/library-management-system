package com.library_management_system.controller;

import org.springframework.web.bind.annotation.*;

import com.library_management_system.dto.LoginRequest;
import com.library_management_system.dto.LoginResponse;
import com.library_management_system.security.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtUtil jwtUtil;

    public AuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {

        if (request.getUsername().equals("admin")
                && request.getPassword().equals("admin123")) {

            String token = jwtUtil.generateToken("admin", "ADMIN");
            return new LoginResponse(token);
        }

        if (request.getUsername().equals("naresh")
                && request.getPassword().equals("user123")) {

            String token = jwtUtil.generateToken("naresh", "USER");
            return new LoginResponse(token);
        }

        throw new RuntimeException("Invalid username or password");
    }
}