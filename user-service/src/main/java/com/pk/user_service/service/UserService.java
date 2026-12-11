package com.pk.user_service.service;

import com.pk.user_service.dto.UserDto;
import com.pk.user_service.dto.UserRequestDto;
import com.pk.user_service.model.User;
import com.pk.user_service.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.stream.Collectors;

import java.util.List;

@Service
public class UserService {
    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    //Create User
    public UserDto createUser(UserRequestDto requestDto){
        User user = User.builder()
                .name(requestDto.getUsername())
                .email(requestDto.getEmail())
                .password(requestDto.getPassword())
                .build();
        User savedUser=userRepository.save(user);
        return mapToDto(savedUser);
    }

    //Update User
    public UserDto updateUser(Long id,UserRequestDto requestDto) {
        // 1. Find the existing user or throw an exception if they don't exist
        User existingUser=userRepository.findById(id)
                .orElseThrow(()->new RuntimeException("User not found with id : "+id));

        // 2. Update the fields with incoming details
        existingUser.setName(requestDto.getUsername());
        existingUser.setEmail(requestDto.getEmail());
        existingUser.setPassword(requestDto.getPassword());

        User updatedUser = userRepository.save(existingUser);
        return mapToDto(existingUser);
    }
    //Get All users
    public List<UserDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }
    // Get User By ID
    public UserDto getUserById(Long id) {
        User user= userRepository.findById(id)
                .orElseThrow(()->new RuntimeException("User Not found id: "+id));
        return mapToDto(user);
    }
    //Delete user
    public void deleteUser(Long id) {
        // 1. Verify the user exists first before trying to delete
        User existingUser = userRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("User not found with id:  "+ id));
        userRepository.delete(existingUser);
    }
    //Helper method to convert Entity to Dto
    private UserDto mapToDto(User user){
        return  UserDto.builder()
                .id(user.getId())
                .username(user.getName())
                .email(user.getEmail())
                .build();
    }
}
