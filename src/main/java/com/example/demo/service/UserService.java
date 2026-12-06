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
//    public UserResponse updateUser(Long id, UserRequest request){
//
//        User existingUser = userRepository.findById(id)
//            .orElseThrow(() -> new UserNotFoundException("Задача с id=" + id + " не найдена"));
//
//        existingUser.setTitle(request.title());
//        existingUser.setDescription(request.description());
//        existingUser.setStatus(request.status());
//        existingUser.setDueDate(request.dueDate());
//
//        User saved = userRepository.save(existingUser);
//        return UserResponse.from(saved);
//    }
//
//    public UserResponse updateStatus(Long id, UserStatus newStatus){
//        User existingUser = userRepository.findById(id)
//            .orElseThrow(() -> new UserNotFoundException("Задача с id=" + id + " не найдена"));
//        existingUser.setStatus(newStatus);
//        User saved = userRepository.save(existingUser);
//        return UserResponse.from(saved);
//    }
//
    public void deleteUser(Long id){
        userRepository.deleteById(id);
    }
//
//    public List<UserResponse> getUsersByStatus(UserStatus status){
//        return userRepository.findByStatus(status).stream()
//            .map(UserResponse::from)
//            .toList();
//    }
}
