package com.pk.user_service.controller;

import com.pk.user_service.dto.UserDto;
import com.pk.user_service.dto.UserRequestDto;
import com.pk.user_service.model.User;
import com.pk.user_service.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users") // Standard pathing prefix
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserDto> createUser(@RequestBody UserRequestDto requestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(requestDto));
    }

    @PutMapping("/{id}")
    public  ResponseEntity<UserDto> updateUser(@PathVariable Long id,@RequestBody UserRequestDto requestDto){
        return ResponseEntity.ok(userService.updateUser(id, requestDto));
    }

    @GetMapping
    public ResponseEntity<List<UserDto>>getAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto>getUserById(@PathVariable Long id){
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
        return  ResponseEntity.ok("User with ID "+id+"has been successful deleted.");
    }
}
