package com.example.demo.mapper;

import com.example.demo.dto.PetRequest;
import com.example.demo.model.Pet;
import org.springframework.stereotype.Component;


@Component
public class PetMapper {

    public Pet toEntity(PetRequest request) {
        Pet pet = new Pet();
        pet.setName(request.name());
        return pet;
    }
}
