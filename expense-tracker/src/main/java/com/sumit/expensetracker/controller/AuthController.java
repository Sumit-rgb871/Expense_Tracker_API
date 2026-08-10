package com.sumit.expensetracker.controller;

import com.sumit.expensetracker.dto.LoginRequestDTO;
import com.sumit.expensetracker.dto.LoginResponseDTO;
import com.sumit.expensetracker.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(
            AuthService authService) {

        this.authService = authService;
    }

    @PostMapping("/login")
    public LoginResponseDTO login(
            @RequestBody LoginRequestDTO request) {

        return authService.login(request);
    }
}