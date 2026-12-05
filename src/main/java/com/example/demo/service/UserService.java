package com.example.demo.service;

import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;
import com.example.demo.model.User;
import com.example.demo.dto.UserRequest;
import com.example.demo.dto.UserResponse;
import java.util.List;

import com.example.demo.exception.UserNotFoundException;

@Service
public class UserService {
    private final UserRepository userRepository;

    UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public List<UserResponse> getAllUsers(){
        return userRepository.findAll().stream()
            .map(UserResponse::toResponse).toList();
    }

    public UserResponse getUserById(Long id){
        User existingUser = userRepository.findById(id)
            .orElseThrow(() -> new UserNotFoundException("Задача с id=" + id + " не найдена"));
        return UserResponse.toResponse(existingUser);
    }

    public UserResponse createUser(UserRequest request)	{
        User task = request.toEntity(request);
        User saved = userRepository.save(task);
        return UserResponse.toResponse(saved);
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
//    public void deleteUser(Long id){
//        userRepository.deleteById(id);
//    }
//
//    public List<UserResponse> getUsersByStatus(UserStatus status){
//        return userRepository.findByStatus(status).stream()
//            .map(UserResponse::from)
//            .toList();
//    }
}
