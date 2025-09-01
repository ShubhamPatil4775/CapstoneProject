package com.usk.ecommerce.controller;

import com.usk.ecommerce.dto.UserLogin;
import com.usk.ecommerce.dto.UserRegistrationRequest;
import com.usk.ecommerce.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;


@RestController
@RequestMapping("api/v1")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody UserRegistrationRequest request){
        userService.registerUser(request);
        return new ResponseEntity<>("User registered Successfully!",HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserLogin login){
           userService.login(login.getEmail(),login.getPassword());

           return new ResponseEntity<>("User Login Successfully..!",HttpStatus.OK);
    }

}

