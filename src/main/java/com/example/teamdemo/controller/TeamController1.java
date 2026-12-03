package com.example.teamdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TeamController1 {

    @GetMapping("/Shravani")
    public String home() {
        return "Welcome to Shravani Team Demo Application";
    }


}
