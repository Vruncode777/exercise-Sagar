package com.example.teamdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TeamController3 {

    @GetMapping("Shreya")
    public String home() {
        return "Welcome to HR Management System -Shreya Application";
    }


}
