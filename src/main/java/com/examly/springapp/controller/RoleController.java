package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Role;
import com.examly.springapp.service.RoleService;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @PostMapping
    public ResponseEntity<Role> createRole(@RequestBody(required = false) Role role) {
        if (role == null) {
            return ResponseEntity.badRequest().build();
        }
        return new ResponseEntity<>(roleService.addRole(role), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Role>> getAllRoles() {
        return ResponseEntity.ok(roleService.getAllRoles());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Role> getRoleById(@PathVariable Long id) {
        return ResponseEntity.ok(roleService.getRoleById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Role> updateRole(@PathVariable Long id, @RequestBody Role role) {
        return ResponseEntity.ok(roleService.updateRole(id, role));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRole(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }
    @GetMapping("/page/{page}/{size}")
public ResponseEntity<?> getRolesWithPagination(
        @PathVariable int page,
        @PathVariable int size) {

    return ResponseEntity.ok(roleService.getRolesWithPagination(page, size));
}

}
