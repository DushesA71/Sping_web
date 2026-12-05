package com.example.demo.dto;

import com.example.demo.model.User;

import java.util.List;

public record UserResponse(
        Long id,
        String login,
        String email,
        int age,
        List<PetResponse> pets
) {
    public static UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getLogin(),
                user.getEmail(),
                user.getAge(),
                user.getPets() == null
                        ? List.of()
                        : user.getPets().stream()
                        .map(PetResponse::toResponse)
                        .toList()
        );
    }
}