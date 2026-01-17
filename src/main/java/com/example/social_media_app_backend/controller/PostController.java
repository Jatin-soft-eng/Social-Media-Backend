package com.example.social_media_app_backend.controller;

import com.example.social_media_app_backend.entity.Post;
import com.example.social_media_app_backend.entity.User;
import com.example.social_media_app_backend.response.ApiResponse;
import com.example.social_media_app_backend.service.PostService;
import com.example.social_media_app_backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PostController {
    @Autowired
    private PostService postService;
    @Autowired
    private UserService  userService;
    @PostMapping("/api/posts")
    public ResponseEntity<Post>createPost(@RequestHeader("Authorization") String jwt,@RequestBody Post post) throws Exception {
        User reqUser=userService.getUserByJwtToken(jwt);
        Post createdPost=postService.creatNewPost(post, reqUser.getId());
        return new ResponseEntity<>(createdPost, HttpStatus.ACCEPTED);
    }
    @DeleteMapping("/api/posts/{postId}")
    public ResponseEntity<ApiResponse>deletePost(@RequestHeader("Authorization") String jwt,@PathVariable Integer postId) throws Exception {
        User reqUser=userService.getUserByJwtToken(jwt);
        String message=postService.deletePost(postId, reqUser.getId());
        ApiResponse res=new ApiResponse(message,true);
        return new ResponseEntity<ApiResponse>(res,HttpStatus.OK);
    }
    @GetMapping("/api/posts/{postId}")
    public ResponseEntity<Post>findPostBYId(@PathVariable Integer postId) throws Exception {
        Post post=postService.findPostById(postId);
        return new ResponseEntity<>(post,HttpStatus.ACCEPTED);

    }
    @GetMapping("/api/posts/user/{userId}")
    public ResponseEntity<List<Post>>findUserPost(@PathVariable Integer userId){
        List<Post> posts=postService.findPostByUserId(userId);
        return new ResponseEntity<List<Post>>(posts,HttpStatus.OK);
    }
    @GetMapping("/api/posts")
    public ResponseEntity<List<Post>>findAllPost(){
        List<Post> posts=postService.findAllPost();
        return new ResponseEntity<List<Post>>(posts,HttpStatus.OK);
    }
    @PutMapping("/api/posts/save/{postId}")
    public ResponseEntity<Post>savedPostHandler(@RequestHeader("Authorization") String jwt,@PathVariable Integer postId) throws Exception {
        User reqUser=userService.getUserByJwtToken(jwt);
        Post post=postService.savedPost(postId, reqUser.getId());
        return new ResponseEntity<Post>(post,HttpStatus.ACCEPTED);
    }
    @PutMapping("/api/posts/like/{postId}")
    public ResponseEntity<Post>likePostHandler(@RequestHeader("Authorization") String jwt,@PathVariable Integer postId) throws Exception {
        User reqUser=userService.getUserByJwtToken(jwt);
        Post post=postService.likePost(postId, reqUser.getId());
        return new ResponseEntity<Post>(post,HttpStatus.ACCEPTED);
    }


}
