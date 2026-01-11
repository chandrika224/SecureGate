package com.example.SecureGate.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @GetMapping("/profile")
    public String userProfile(Authentication authentication) {
        return "Hello" + authentication.getName() + ", welcome to USER area!";
    }

    @GetMapping("/dashboard")
    public String dashboard(){
        return "User dashboard: Accessible by USER and ADMIN";
    }
}
