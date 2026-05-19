package com.example.work.controller;

import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.work.entity.file;

@CrossOrigin
@RequestMapping("/files")
public class filecontroller {

    @GetMapping("/getallfiles")
    public List<file> getAllFiles() {
        return new ArrayList<>();
    }
    @RequestMapping("/upload")
    public String uploadFile() {
        return "File uploaded successfully";
    }
    @RequestMapping("/delete")
    public String deleteFile() {
        return "File deleted successfully";
    }
    @PostMapping("/update")
    public String updateFile() {
        return "File updated successfully";
    }

    
}

