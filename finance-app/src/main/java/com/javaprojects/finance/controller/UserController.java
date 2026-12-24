package com.javaprojects.finance.controller;


import com.javaprojects.finance.dto.UserRequestDto;
import com.javaprojects.finance.dto.UserResponseDto;
import com.javaprojects.finance.entity.User;
import com.javaprojects.finance.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;

        @GetMapping("/test")
        public String test(){
        return "Hello";
    }

        @GetMapping("/test2")
        public String test2(){return "Rest API reated successfully" ; }

        public UserController(UserService userService) {
            this.userService = userService;
        }

        @PostMapping
        public ResponseEntity<UserResponseDto> createUser(
                @RequestBody UserRequestDto request) {

            return ResponseEntity.ok(
                    userService.createUser(request)
            );
        }

        @GetMapping("/{id}")
        public ResponseEntity<UserResponseDto> getUserById(
                @PathVariable Long id) {

            return ResponseEntity.ok(
                    userService.getUserById(id)
            );
        }
        @GetMapping("/getAllUsers")
        public ResponseEntity<List<UserResponseDto>> getAllUsers(){
                List<UserResponseDto> users = userService.getAllUsers();

                return ResponseEntity.ok(users);

        }

        @DeleteMapping("/{id}")
        public ResponseEntity<Void> deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
        }

        @PutMapping("/{id}")
        public ResponseEntity<UserResponseDto> updateUser(@PathVariable Long id, @RequestBody UserRequestDto request){
           UserResponseDto response = userService.updateUser(id, request);
           return ResponseEntity.ok(response);
        }

        @PatchMapping("/{id}")
        public ResponseEntity<UserResponseDto> patchUser(@PathVariable Long id, @RequestBody UserRequestDto request){
            UserResponseDto response = userService.patchUser(id, request);
            return ResponseEntity.ok(response);
        }
    }

