package com.example.pertemuan5.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UserController {

    private final String USERNAME = "admin";
    private final String PASSWORD = "123";

    @GetMapping("/")
    public String loginpage(){
        return "login";
    }
