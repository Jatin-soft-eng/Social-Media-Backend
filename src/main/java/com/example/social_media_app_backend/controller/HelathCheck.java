package com.example.social_media_app_backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelathCheck {
    @GetMapping
    public String gethealth(){
        return "Hello welcome to our social media app";
    }
}
