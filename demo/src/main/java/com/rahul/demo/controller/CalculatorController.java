package com.rahul.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CalculatorController {

    // URL: /add?num1=10&num2=5
    @GetMapping("/add")
    public String add(@RequestParam int num1, @RequestParam int num2) {
        int sum = num1 + num2;
        return "Sum of " + num1 + " and " + num2 + " is " + sum;
    }

    // URL: /multiply?num1=10&num2=5
    @GetMapping("/multiply")
    public String multiply(@RequestParam int num1, @RequestParam int num2) {
        int product = num1 * num2;
        return "Product of " + num1 + " and " + num2 + " is " + product;
    }

    @GetMapping("/Sub")
    public int Subtract(@RequestParam int num1, @RequestParam int num2){
        return num1-num2;

    }


}
