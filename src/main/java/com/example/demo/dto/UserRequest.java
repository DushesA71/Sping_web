package com.example.demo.dto;

import com.example.demo.model.User;

import java.util.List;

public record UserRequest(Long id,
                          String login,
                          String email,
                          int age,
                          List<PetRequest> pets) {
    public static User toEntity(UserRequest user) {
        User userEntity = new User();
        userEntity.setId(user.id);
        userEntity.setLogin(user.login);
        userEntity.setEmail(user.email);
        userEntity.setAge(user.age);
        userEntity.setPets(user.pets().stream()
                           .map(PetRequest::toEntity).toList());
        return userEntity;
    }
}
