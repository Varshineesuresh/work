package com.example.work.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.work.entity.file;
import com.example.work.entity.user;

@CrossOrigin
@RestController
@RequestMapping("/admin")
public class admincontroller {
    
    @GetMapping("/getallusers")
    public List<user> getAllUsers() {
        // Logic to retrieve all users from the database
        return List.of();
    }

    @GetMapping("/getallfiles")
    public List<file> getAllFiles() {
        // Logic to retrieve all files from the database
        return List.of();
    }

    @PutMapping("/updateuser")
    public user updateUser(user updatedUser) {
        // Logic to update user information in the database
        return updatedUser;
    }

    @DeleteMapping("/deletesystem")
    public String deleteSystem() {
        // Logic to delete a system from the database
        return "System deleted successfully";
    }
}
