package com.example.social_media_app_backend.controller;

import com.example.social_media_app_backend.entity.Reels;
import com.example.social_media_app_backend.entity.User;
import com.example.social_media_app_backend.service.ReelsService;
import com.example.social_media_app_backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ReelsController {
    @Autowired
    private ReelsService reelsService;
    @Autowired
    private UserService userService;
    @PostMapping("/api/reels")
    public Reels createReels(@RequestBody Reels reels, @RequestHeader("Authorization")String jwt){
        User reqUser=userService.getUserByJwtToken(jwt);
        Reels createdReels=reelsService.creatReels(reels,reqUser);
        return createdReels;
    }
    @GetMapping("api/reels")
    public List<Reels>findAllReels(){
       List<Reels>reels=reelsService.findAllReels();
       return reels;
    }
    @GetMapping("/api/reels/user/{userId}")
    public List<Reels>findUserReels(@PathVariable Integer userId) throws Exception {
        List<Reels>reels=reelsService.findUsersReels(userId);
        return reels;
    }


}
