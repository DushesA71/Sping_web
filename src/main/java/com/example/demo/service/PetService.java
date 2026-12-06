package com.example.demo.service;

import com.example.demo.exception.PetNotFoundException;
import com.example.demo.model.Pet;
import com.example.demo.model.User;
import com.example.demo.repository.PetRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PetService {

    private final PetRepository petRepository;

    private final UserService userService;

    PetService(PetRepository petRepository, UserService userService) {
        this.petRepository = petRepository;
        this.userService = userService;
    }

    @Transactional
    public Pet createPet(long userId, String name) {
        User owner = userService.getUserById(userId);

        Pet pet = new Pet();
        pet.setName(name);
        pet.setOwner(owner);

        return petRepository.save(pet);
    }

    @Transactional(readOnly = true)
    public Pet getPetById(Long id) {
        return petRepository.findById(id)
                .orElseThrow(() -> new PetNotFoundException("Питомец с id=" + id + " не найден"));
    }

    @Transactional
    public void deletePet(Long id) {
        petRepository.delete(getPetById(id));
    }
}
