package com.examly.springapp.controller;

import java.util.List;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Profile;
import com.examly.springapp.repository.ProfileRepo;

@RestController
@RequestMapping("/api/profiles")
public class ProfileController {

    private final ProfileRepo repo;

    public ProfileController(ProfileRepo repo) {
        this.repo = repo;
    }

    @PostMapping
    public ResponseEntity<Profile> addProfile(@RequestBody Profile profile) {
        return new ResponseEntity<>(repo.save(profile), HttpStatus.CREATED);
    }

    @GetMapping
    public List<Profile> getAllProfiles() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Profile getProfileById(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Profile updateProfile(@PathVariable Long id, @RequestBody Profile profile) {
        Profile existing = repo.findById(id).orElse(null);
        if (existing != null) {
            existing.setFirstName(profile.getFirstName());
            existing.setLastName(profile.getLastName());
            existing.setAddress(profile.getAddress());
            existing.setDob(profile.getDob());
            existing.setGender(profile.getGender());
            return repo.save(existing);
        }
        return null;
    }
    @GetMapping("/name/{name}")
public ResponseEntity<List<Profile>> getProfilesByName(@PathVariable String name) {
    return ResponseEntity.ok(repo.findByFirstName(name));
}

@GetMapping("/search/{name}/{address}")
public ResponseEntity<List<Profile>> getProfilesByNameAndAddress(
        @PathVariable String name,
        @PathVariable String address) {

    return ResponseEntity.ok(repo.findByFirstNameAndAddress(name, address));
}

}
