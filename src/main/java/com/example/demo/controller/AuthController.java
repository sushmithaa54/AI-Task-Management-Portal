package com.example.demo.controller;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.service.AuthService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    @Autowired
    private AuthService authService;

    @GetMapping("/auth/register")
    public String registerPage() {
        return "register";
    }

    @GetMapping("/auth/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/auth/register")
    public String register(RegisterRequest request) {

        authService.register(request);

        return "redirect:/auth/login";
    }

    @PostMapping("/auth/login")
    public String login(LoginRequest request) {

        String result = authService.login(request);

        if(result.equals("Login Successful")) {
            return "redirect:/";
        }

        return "redirect:/auth/login";
    }
}