package com.project.MotoXpert;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class Usercontroller {

    @Autowired
    Userservice userservice;

    @GetMapping("/users")
    public List<Users> getusers() {
        return userservice.getusers();
    }

    @PostMapping("/public/signin")
    public String adduser(@ModelAttribute Users user) {

        System.out.println("Username: " + user.getUsername());

        System.out.println("Password received: " +
            (user.getPassword() == null ? "NULL" : "PRESENT"));

        userservice.adduser(user);

        return "User added successfully";
    }
}