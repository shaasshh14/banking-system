package com.shashank.banking_system.controller;

import com.shashank.banking_system.dto.CreateAccountRequest;
import com.shashank.banking_system.entity.Account;
import com.shashank.banking_system.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @Autowired
    private AccountService service;

    @PostMapping("/create")
    public Account createAccount(
            @RequestBody CreateAccountRequest req) {

        return service.createAccount(req);
    }
}