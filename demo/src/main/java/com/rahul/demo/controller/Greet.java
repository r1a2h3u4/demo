package com.rahul.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class Greet {
    @GetMapping("/greet")
    @ResponseBody
    public String greetUser(@RequestParam(defaultValue = "Guest") String name) {
        return "Hello " + name + ", welcome to Spring Boot!";
    }

}
