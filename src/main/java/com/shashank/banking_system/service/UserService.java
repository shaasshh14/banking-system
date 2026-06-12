package com.shashank.banking_system.service;

import com.shashank.banking_system.dto.UserRequest;
import com.shashank.banking_system.entity.User;
import com.shashank.banking_system.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public User register(UserRequest req) {

        User u = new User();

        u.setName(req.getName());
        u.setEmail(req.getEmail());
        u.setPassword(req.getPassword());

        return repo.save(u);
    }

    public List<User> getAllUsers() {
        return repo.findAll();
    }

}