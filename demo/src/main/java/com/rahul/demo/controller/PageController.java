package com.rahul.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller  // Important! Tells Spring this serves HTML pages
public class PageController {

    @GetMapping("/register-page")
    public String showRegisterPage() {
        return "register"; // Spring Boot looks for templates/register.html
    }
}
