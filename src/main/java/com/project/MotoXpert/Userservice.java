package com.project.MotoXpert;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class Userservice {

    @Autowired
    UserDetailsrepo repo;

    @Autowired
    PasswordEncoder passwordEncoder;

    public void adduser(Users user) {

        if (user.getPassword() == null ||
            user.getPassword().isBlank()) {
            throw new IllegalArgumentException("Password is required");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        
        
        user.setRoles("USERS");

        repo.save(user);
    }

    public List<Users> getusers() {
        return repo.findAll();
    }
}