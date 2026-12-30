package com.showsphere.backend.controller;

import com.showsphere.backend.dto.UserRequestDTO;
import com.showsphere.backend.dto.UserResponseDTO;
import com.showsphere.backend.entity.User;
import com.showsphere.backend.service.UserService;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    //1.Resister User
    @PostMapping
    public ResponseEntity<UserResponseDTO> registerUser(@Valid  @RequestBody UserRequestDTO user){
        return ResponseEntity.ok(userService.registerUser(user));
    }

    //2.Get User By Id
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id ){
        return userService.getUserById(id).
                map(ResponseEntity::ok).
                orElse(ResponseEntity.notFound().build());
    }

    //3.Get All Users
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers());
    }
    //4.Get user by email
    @GetMapping("/email/{email}")
    public ResponseEntity<User> getUserByEmail(@PathVariable String email ){
        return userService.findByEmail(email).
                map(ResponseEntity::ok).
                orElse(ResponseEntity.notFound().build());
    }
    //5.Update User
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody User user){
        return ResponseEntity.ok(userService.updateUser(id, user));
    }
    //6.Delete User
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
