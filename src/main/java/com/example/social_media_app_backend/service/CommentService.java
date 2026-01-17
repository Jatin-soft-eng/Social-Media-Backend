package com.example.social_media_app_backend.service;

import com.example.social_media_app_backend.entity.Comment;
import org.springframework.stereotype.Service;

public interface CommentService {
    public Comment creatComment(Comment comment,Integer postId, Integer userId) throws Exception;
    public Comment likeComment(Integer CommentId, Integer userId) throws Exception;
    public Comment findCommentById(Integer CommentId) throws Exception;
}
