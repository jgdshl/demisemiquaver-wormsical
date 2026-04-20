package com.demisemiquaver.wormsical.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demisemiquaver.wormsical.dto.UserRequestDto;
import com.demisemiquaver.wormsical.services.UserService;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @Autowired private UserService userService;

    @GetMapping("{username}")
    ResponseEntity<?> getByUsername(@PathVariable String username) {
        // debug
        System.out.println("GET @PathVariable username = " + username);
        var found = userService.findByUsername(username);
        return found.isEmpty()
            ? ResponseEntity.status(HttpStatus.NOT_FOUND).build()
            : ResponseEntity.status(HttpStatus.OK).body(found.get());
    }

    @PostMapping()
    ResponseEntity<?> createUser(@RequestBody UserRequestDto user) {
        var signedUser = userService.signUpNewUser(user);
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(signedUser);
    }
    
}
