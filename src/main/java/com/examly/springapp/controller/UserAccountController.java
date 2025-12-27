package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.UserAccount;
import com.examly.springapp.repository.UserAccountRepo;

@RestController
@RequestMapping("/api/users")
public class UserAccountController {

    private final UserAccountRepo repo;

    public UserAccountController(UserAccountRepo repo) {
        this.repo = repo;
    }

    @PostMapping
    public UserAccount createUser(@RequestBody UserAccount user) {
        return repo.save(user);
    }
}
