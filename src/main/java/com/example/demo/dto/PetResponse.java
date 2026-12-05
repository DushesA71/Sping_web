package com.example.demo.dto;

import com.example.demo.model.Pet;
import com.example.demo.model.User;

public record PetResponse(String name,
                          User owner) {
    public static PetResponse toResponse(Pet pet){
        return new PetResponse(
                pet.getName(),
                pet.getOwner()
        );
    }
}
