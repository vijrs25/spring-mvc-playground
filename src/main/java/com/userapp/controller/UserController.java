package com.userapp.controller;
	
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.userapp.model.User;
import com.userapp.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping(consumes = "application/json")
    public String addUser(@RequestBody(required = false) User user) {
        System.out.println("post user");
    	service.addUser(user);
        
        return "User added successfully";
    }
    
    @PostMapping("/test")
    public String test() {
        System.out.println("POST HIT 🔥");
        return "working";
    }
    
    @GetMapping
    public List<User> getUsers() {
    	System.out.println("get Users");
        return service.getUsers();
    }
}


