package com.example.social_media_app_backend.controller;

import com.example.social_media_app_backend.Repository.UserRepository;
import com.example.social_media_app_backend.entity.User;
import com.example.social_media_app_backend.service.UserServiceImplementation;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class UserController {
@Autowired
private UserRepository userRepository;
@Autowired
private UserServiceImplementation userService;

    @GetMapping("/api/users")
    public List<User>getUsers(){
       List<User>users=userRepository.findAll();
        return users;
    }
    @GetMapping("/api/users/{id}")
    public User getUserById(@PathVariable("id") Integer id)throws Exception{
       User user=userService.findUserById(id);
       return user;
    }

    @PutMapping("/api/users")
    public User updatedUser(@RequestHeader("Authorization") String jwt,@RequestBody User updateduser) throws Exception {
        User reqUser=userService.getUserByJwtToken(jwt);
        User updatedUser=userService.updateUser(updateduser, reqUser.getId());
        return updatedUser;
    }
    @PutMapping("/api/users/follow/{id2}")
   public User followUserHandler(@RequestHeader("Authorization") String jwt,@PathVariable Integer id2) throws Exception {
        User reqUser=userService.getUserByJwtToken(jwt);
        User user=userService.followUser(reqUser.getId(),id2);
        return user;
   }
   @GetMapping("/api/users/search")
   public List<User> searchUser(@RequestParam("query")String query){
        List<User> users=userService.searchUser(query);
        return users;
   }
   @GetMapping("/api/users/profile")
    public User getUserByJwtToken(@RequestHeader("Authorization") String jwt){
      User user=userService.getUserByJwtToken(jwt);
      user.setPassword(null);
       return user;
   }
}
