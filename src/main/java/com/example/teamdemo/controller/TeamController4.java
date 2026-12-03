package com.example.teamdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;

public class TeamController4 {
    @GetMapping("Ankita")
    public String home() {
        return "Welcome Ankita,This is your Application";
    }


}


