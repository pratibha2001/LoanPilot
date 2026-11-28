package com.homeloan.leadportal.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {

    @GetMapping("/api/v1/welcome")
    public String welcome() {
        return "Welcome to the Home Loan Lead Portal";
    }
}