package com.example.social_media_app_backend.Repository;

import com.example.social_media_app_backend.entity.Reels;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReelsRepository extends JpaRepository<Reels,Integer> {
    public List<Reels>findByUserId(Integer userId);
}
