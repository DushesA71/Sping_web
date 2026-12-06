package com.example.demo.controller;

import com.example.demo.dto.PetRequest;
import com.example.demo.mapper.PetMapper;
import com.example.demo.service.PetService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import com.example.demo.dto.UserRequest;
import com.example.demo.dto.UserResponse;
import com.example.demo.service.UserService;
import java.util.List;

import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {
    final UserService userService;
    final PetService petService;
    final PetMapper petMapper;

    UserController(UserService userService, PetMapper petMapper, PetService petService) {
        this.userService = userService;
        this.petMapper = petMapper;
        this.petService = petService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable Long id) {
        return ResponseEntity.ok(UserResponse.toResponse(userService.getUserById(id)));
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> getUsers(){
        return ResponseEntity.ok(userService.getAllUsers().stream().map(UserResponse::toResponse).toList());
    }

    @PostMapping
    public ResponseEntity<UserResponse> createUsers(@Valid @RequestBody UserRequest request){
        UserResponse created = UserResponse.toResponse(userService.createUser(request.toEntity()));
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}/pets")
    public ResponseEntity<UserResponse> givePetToUser(@PathVariable Long id, @Valid @RequestBody PetRequest request){
        UserResponse updatedUser = UserResponse.toResponse(userService.givePetToUser(id, petMapper.toEntity(request)));
        return ResponseEntity.status(HttpStatus.OK).body(updatedUser);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("pets/{petId}")
    public ResponseEntity<Void> deletePet(@PathVariable Long petId){
        petService.deletePet(petId);
        return ResponseEntity.noContent().build();
    }
}
