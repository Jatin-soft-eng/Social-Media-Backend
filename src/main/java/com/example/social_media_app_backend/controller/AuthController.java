package com.example.social_media_app_backend.controller;

import com.example.social_media_app_backend.Repository.UserRepository;
import com.example.social_media_app_backend.entity.User;
import com.example.social_media_app_backend.request.LoginRequest;
import com.example.social_media_app_backend.response.AuthResponse;
import com.example.social_media_app_backend.service.CustomUserDetailsService;
import com.example.social_media_app_backend.service.UserService;
import com.example.social_media_app_backend.utility.JwtProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private UserService userService;
    @Autowired
    private UserRepository  userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private CustomUserDetailsService customUserDetailsService;
    @PostMapping("/signup")
    public AuthResponse creatnewUser(@RequestBody User user) throws Exception {
        User isExist=userRepository.findByEmail(user.getEmail());
        if (isExist!=null){
            throw new Exception("this email already used with another account");
        }
        User Newuser=new User();
        Newuser.setEmail(user.getEmail());
        Newuser.setPassword(passwordEncoder.encode(user.getPassword()));
        Newuser.setFirstName(user.getFirstName());
        Newuser.setLastName(user.getLastName());
        userRepository.save(Newuser);
        Authentication authentication = new UsernamePasswordAuthenticationToken(Newuser.getEmail(),Newuser.getPassword());
        String token= JwtProvider.generateToken(authentication);
        AuthResponse res=new AuthResponse(token,"Registered Successfully!");
        return res;
    }
    @PostMapping("/signin")
    public AuthResponse signin(@RequestBody LoginRequest loginRequest){
        Authentication authentication=authenticate(loginRequest.getEmail(),loginRequest.getPassword());
        String token= JwtProvider.generateToken(authentication);
        AuthResponse res=new AuthResponse(token,"Login Successfully!");
        return res;
    }

    private Authentication authenticate(String email, String password) {
        UserDetails userDetails=customUserDetailsService.loadUserByUsername(email);
        if (userDetails==null){
            throw new BadCredentialsException("invalid username");
        }
        if (!passwordEncoder.matches(password,userDetails.getPassword())){
            throw new BadCredentialsException("password not match");
        }
        return new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
    }
}
