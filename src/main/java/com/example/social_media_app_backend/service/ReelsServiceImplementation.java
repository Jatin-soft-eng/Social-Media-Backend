package com.example.social_media_app_backend.service;

import com.example.social_media_app_backend.Repository.ReelsRepository;
import com.example.social_media_app_backend.entity.Reels;
import com.example.social_media_app_backend.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ReelsServiceImplementation implements ReelsService{
    @Autowired
    private ReelsRepository reelsRepository;
    @Autowired
    private UserService userService;
    @Override
    public Reels creatReels(Reels reels, User user) {
        Reels creatReels=new Reels();
        creatReels.setTitle(reels.getTitle());
        creatReels.setUser(user);
        creatReels.setVideo(reels.getVideo());
        return reelsRepository.save(creatReels);
    }

    @Override
    public List<Reels> findAllReels() {
        return reelsRepository.findAll();
    }

    @Override
    public List<Reels> findUsersReels(Integer userId) throws Exception {
        userService.findUserById(userId);
        return reelsRepository.findByUserId(userId);
    }
}
