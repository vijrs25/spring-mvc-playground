package com.userapp.controller;


import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    @GetMapping("/hello")
    public String hello() {
    	System.out.println("Hello");
        return "Spring MVC Working 🔥";
    }
}


