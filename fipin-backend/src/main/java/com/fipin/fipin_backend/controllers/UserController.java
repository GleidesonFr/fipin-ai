package com.fipin.fipin_backend.controllers;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.fipin.fipin_backend.data.LoginDTO;
import com.fipin.fipin_backend.data.LoginResponseDTO;
import com.fipin.fipin_backend.data.UsersDTO;
import com.fipin.fipin_backend.errors.UserNotFoundException;
import com.fipin.fipin_backend.errors.UserOrPasswordInvalidException;
import com.fipin.fipin_backend.models.UsersModel;
import com.fipin.fipin_backend.services.AuthService;
import com.fipin.fipin_backend.services.UserService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<UsersModel> register(@RequestBody UsersDTO usersDTO) {
        UsersModel users = userService.createUser(usersDTO);
        return new ResponseEntity<>(users, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginDTO loginDTO) {
        try{
            LoginResponseDTO loginResponse = authService.login(loginDTO);
            return new ResponseEntity<>(loginResponse, HttpStatus.OK);
        }catch(UserOrPasswordInvalidException e){
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } 
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsersModel> getUser(@PathVariable UUID id) {
        try{
            UsersModel usersModel = userService.findUserById(id);
            return new ResponseEntity<>(usersModel, HttpStatus.OK);
        }catch(UserNotFoundException e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @PostMapping("/{id}")
    public ResponseEntity<Boolean> deleteUser(@PathVariable UUID id) {
        userService.deleteUser(id);
        return new ResponseEntity<>(HttpStatus.ACCEPTED);
    }
}
