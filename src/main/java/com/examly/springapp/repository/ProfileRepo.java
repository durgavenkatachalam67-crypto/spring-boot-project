package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Profile;

@Repository
public interface ProfileRepo extends JpaRepository<Profile, Long> {

    @Query("SELECT p FROM Profile p WHERE p.firstName = :name")
    List<Profile> findByFirstName(String name);

    @Query("SELECT p FROM Profile p WHERE p.firstName = :name AND p.address = :address")
    List<Profile> findByFirstNameAndAddress(String name, String address);
}
