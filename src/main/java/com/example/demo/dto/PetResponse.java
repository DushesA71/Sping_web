package com.example.demo.dto;

import com.example.demo.model.Pet;

public record PetResponse(Long id,
                          String name) {

    public static PetResponse toResponse(Pet pet) {

        return new PetResponse(
                pet.getId(),
                pet.getName()
        );
    }
}
