package com.workintech.twitter_api.controller;

import com.workintech.twitter_api.entity.AppUser;
import com.workintech.twitter_api.service.AuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationService authenticationService;

    @Autowired
    public AuthController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }
/*
http://localhost:3000/auth/register

{
    "userName": "hocam",
    "email": "workintech@test.com",
    "password": "4870076"
}
 */
    @PostMapping("/register")
    public AppUser register(@RequestBody AppUser appUser) {
        return authenticationService.register(
                appUser.getUsername(),
                appUser.getEmail(),
                appUser.getPassword()
        );
    }
}