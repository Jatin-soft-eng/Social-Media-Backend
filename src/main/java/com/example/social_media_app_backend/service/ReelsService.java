package com.example.social_media_app_backend.service;

import com.example.social_media_app_backend.entity.Reels;
import com.example.social_media_app_backend.entity.User;

import java.util.List;

public interface ReelsService {
    public Reels creatReels(Reels reels, User user);
    public List<Reels>findAllReels();
    public List<Reels>findUsersReels(Integer userId) throws Exception;
}
