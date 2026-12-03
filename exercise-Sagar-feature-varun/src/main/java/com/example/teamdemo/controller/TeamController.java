package com.example.teamdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TeamController {

    @GetMapping("/")
    public String home() {
        return "Welcome to Team Demo Application";
    }

    // Member 1: Add the patient endpoint here.

    // Member 2: Add the doctor endpoint here.
    // Member 3
    public String varun() {
        return "Hello from Varun!";
    }

    // Member 4: 
    public String Jitendra() {
        return "Hello Jitendra";
    }
}
