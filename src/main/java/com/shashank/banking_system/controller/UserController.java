package com.shashank.banking_system.controller;

import com.shashank.banking_system.dto.UserRequest;
import com.shashank.banking_system.entity.User;
import com.shashank.banking_system.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public User register(@RequestBody UserRequest req) {
        return service.register(req);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return service.getAllUsers();
    }

}