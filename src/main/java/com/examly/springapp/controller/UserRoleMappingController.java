package com.examly.springapp.controller;

import java.util.List;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.repository.UserRoleMappingRepo;

@RestController
@RequestMapping("/api/userRoleMappings")
public class UserRoleMappingController {

    private final UserRoleMappingRepo repo;

    public UserRoleMappingController(UserRoleMappingRepo repo) {
        this.repo = repo;
    }

    @PostMapping
    public ResponseEntity<UserRoleMapping> add(@RequestBody UserRoleMapping mapping) {
        return new ResponseEntity<>(repo.save(mapping), HttpStatus.CREATED);
    }

    @GetMapping
    public List<UserRoleMapping> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public UserRoleMapping getById(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public UserRoleMapping update(@PathVariable Long id, @RequestBody UserRoleMapping mapping) {
        mapping.setId(id);
        return repo.save(mapping);
    }
    @GetMapping("/user/{userId}")
public ResponseEntity<List<UserRoleMapping>> getByUserId(@PathVariable Long userId) {

    List<UserRoleMapping> list = repo.findByUserId(userId);

    if (list.isEmpty()) {
        return ResponseEntity.noContent().build();   // 👈 IMPORTANT
    }
    return ResponseEntity.ok(list);
}

@GetMapping("/user/{userId}/role/{roleId}")
public ResponseEntity<UserRoleMapping> getByUserIdAndRoleId(
        @PathVariable Long userId,
        @PathVariable Long roleId) {

    return repo.findByUserIdAndRoleId(userId, roleId)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.noContent().build());
}

}
