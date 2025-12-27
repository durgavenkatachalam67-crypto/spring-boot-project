package com.examly.springapp.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.examly.springapp.model.Role;

import java.util.List;

public interface RoleRepo extends JpaRepository<Role, Long> {

    List<Role> findAllByOrderByRoleNameAsc();
}
