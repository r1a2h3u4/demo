package com.rahul.demo.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    // URL example (Postman or browser with POST request)
    @PostMapping("/register")
    public String registerUser(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String password
    ) {
        // For now, we are just returning a message
        return "User registered successfully! Name: " + name + ", Email: " + email;
    }
}
