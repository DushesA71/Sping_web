package com.example.demo.dto;

import com.example.demo.model.Pet;
import com.example.demo.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public record UserRequest(Long id,
                          String login,
                          String email,
                          int age,
                          List<PetRequest> pets) {

    public User toEntity() {
        User user = new User();
        user.setId(id);
        user.setLogin(login);
        user.setEmail(email);
        user.setAge(age);

        if (pets != null) {
            user.setPets(pets.stream()
                    .map(pet -> {
                        Pet entityPet = new Pet();
                        entityPet.setName(pet.name());
                        entityPet.setOwner(user);
                        return entityPet;
                    })
                    .collect(Collectors.toCollection(ArrayList::new)));
        }
        return user;
    }
}
