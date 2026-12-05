package com.example.demo.dto;

import com.example.demo.model.Pet;
import com.example.demo.model.User;

public record PetRequest(String name,
                          User owner) {
    public static Pet toEntity(PetRequest pet){
        Pet petEntity = new Pet();
        petEntity.setName(pet.name);
        petEntity.setOwner(pet.owner);
        return petEntity;
    }
}
