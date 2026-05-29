package com.logesh.spring_sec_demo.controller;

import java.net.Authenticator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.RestController;

import com.logesh.spring_sec_demo.model.User;
import com.logesh.spring_sec_demo.service.JwtService;
import com.logesh.spring_sec_demo.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
public class UserController {

    @Autowired
    private UserService service;

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private JwtService jwtService;

    @PostMapping("register")
    public User saveUser(@RequestBody User usr) {        
        return service.saveUser(usr);
    }

    @PostMapping("login")
    public String loginUser(@RequestBody User usr) {

        Authentication auth = authManager.
                                        authenticate(new UsernamePasswordAuthenticationToken(usr.getUsername(), usr.getPassword()));

        if(auth.isAuthenticated())
        {
            return jwtService.generateToken(usr.getUsername());
        }
        else
        {
            return "Login Failed";
        }
    }
}
