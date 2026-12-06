package com.example.demo.service;

import com.example.demo.model.Pet;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.model.User;
import java.util.List;

import com.example.demo.exception.UserNotFoundException;

@Service
public class UserService {
    private final UserRepository userRepository;

    UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    @Transactional(readOnly = true)
    public User getUserById(Long id){
        return userRepository.findById(id)
            .orElseThrow(() -> new UserNotFoundException("Пользователь с id=" + id + " не найдена"));
    }

    @Transactional
    public User createUser(User user){
        return userRepository.save(user);
    }

    @Transactional
    public User givePetToUser(Long id, Pet pet){
        User existingUser = getUserById(id);
        pet.setOwner(existingUser);
        existingUser.getPets().add(pet);
        return userRepository.save(existingUser);
    }


    public void deleteUser(Long id){
        userRepository.deleteById(id);
    }

}
