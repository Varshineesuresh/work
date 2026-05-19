package com.example.work.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.work.entity.file;
@CrossOrigin
@RequestMapping("/files")
public class systemcontroller {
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
    @RequestMapping("/update")
    public String updateFile() {
        return "File updated successfully";
    }
    @PostMapping("/add")
    public String addFile() {
        return "File added successfully";
    }
    @PostMapping("/remove")
    public String removeFile() {
        return "File removed successfully";
    }
    @RequestMapping("/download")
    public String downloadFile() {
        return "File downloaded successfully";
    }
    @RequestMapping("/share")
    public String shareFile() {
        return "File shared successfully";
    }
}
