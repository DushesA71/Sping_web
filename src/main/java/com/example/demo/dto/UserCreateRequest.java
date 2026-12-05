package com.example.demo.dto;

import com.example.demo.model.User;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public record UserCreateRequest(@NotBlank String login, @NotNull int age, @Email String email) {

    public User toEntity(){
        User user = new User();
        user.setLogin(this.login);
        user.setAge(this.age);
        user.setEmail(this.email);
        return user;
    }
}
