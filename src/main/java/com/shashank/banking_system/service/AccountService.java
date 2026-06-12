package com.shashank.banking_system.service;

import com.shashank.banking_system.dto.CreateAccountRequest;
import com.shashank.banking_system.entity.Account;
import com.shashank.banking_system.entity.User;
import com.shashank.banking_system.repository.AccountRepository;
import com.shashank.banking_system.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepo;

    @Autowired
    private UserRepository userRepo;

    public Account createAccount(CreateAccountRequest req) {

        User user = userRepo.findById(req.getUserId())
                .orElseThrow();

        Account acc = new Account();

        acc.setAccountType(req.getAccountType());

        acc.setBalance(req.getOpeningDeposit());

        acc.setAccountNumber(
                "ACC" + System.currentTimeMillis()
        );

        acc.setUser(user);

        return accountRepo.save(acc);
    }
}