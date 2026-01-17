package com.example.social_media_app_backend.controller;

import com.example.social_media_app_backend.entity.Comment;
import com.example.social_media_app_backend.entity.User;
import com.example.social_media_app_backend.service.CommentService;
import com.example.social_media_app_backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class CommentController {
    @Autowired
    private CommentService commentService;
    @Autowired
    private UserService userService;
    @PostMapping("api/comment/post/{postId}")
    public Comment creatComment(@RequestBody Comment comment, @RequestHeader("Authorization")String jwt,
                                @PathVariable("postId") Integer postId) throws Exception {
        User user=userService.getUserByJwtToken(jwt);
        Comment createdComment=commentService.creatComment(comment,postId, user.getId());
        return createdComment;
    }
    @PutMapping("api/comment/like/{commentId}")
    public Comment likeComment( @RequestHeader("Authorization")String jwt,
                                @PathVariable("commentId") Integer commentId) throws Exception {
        User user=userService.getUserByJwtToken(jwt);
        Comment likedComment=commentService.likeComment(commentId, user.getId());
        return likedComment;
    }
}
