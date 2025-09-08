package com.jwt.authentication.controller;

import com.jwt.authentication.dto.LoginDto;
import com.jwt.authentication.dto.RegisterDto;
import com.jwt.authentication.model.User;
import com.jwt.authentication.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @Autowired
    private UserService userService;


    @PostMapping("/register")
    ResponseEntity<User> registerUser(@Valid @RequestBody RegisterDto body){
        return ResponseEntity.ok(userService.registerUser(body));
    }

    @PostMapping("/login")
    ResponseEntity<String> registerUser(@Valid @RequestBody LoginDto body){
        return ResponseEntity.ok(userService.login(body));
    }

    @GetMapping("/profile")
    ResponseEntity<User> getUer(){
        return ResponseEntity.ok(userService.getUser());
    }

}
