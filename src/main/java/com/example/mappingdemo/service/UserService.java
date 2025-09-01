
package com.example.mappingdemo.service;

import com.example.mappingdemo.dto.UserDto;
import com.example.mappingdemo.entity.User;
import com.example.mappingdemo.dto.CreateUserRequest;

import com.example.mappingdemo.mapper.ManualUserMapper;
import com.example.mappingdemo.mapper.MapStructUserMapper;
import com.example.mappingdemo.mapper.ModelMapperUserMapper;
import com.example.mappingdemo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.Valid;
import java.util.List;

@Service
@RequiredArgsConstructor
@Validated
public class UserService {
    
    private final UserRepository userRepository;
    private final MapStructUserMapper mapStructMapper;
    private final ModelMapperUserMapper modelMapper;
    private final ManualUserMapper manualMapper;
    
    // MapStruct implementation
    public UserDto createUserWithMapStruct(@Valid CreateUserRequest request) {
        User user = mapStructMapper.toEntity(request);
        User savedUser = userRepository.save(user);
        return mapStructMapper.toDto(savedUser);
    }
    
    public List<UserDto> getAllUsersWithMapStruct() {
        List<User> users = userRepository.findAll();
        return mapStructMapper.toDtoList(users);
    }
    
    // ModelMapper implementation
    public UserDto createUserWithModelMapper(@Valid CreateUserRequest request) {
        User user = modelMapper.toEntity(request);
        User savedUser = userRepository.save(user);
        return modelMapper.toDto(savedUser);
    }
    
    public List<UserDto> getAllUsersWithModelMapper() {
        List<User> users = userRepository.findAll();
        return modelMapper.toDtoList(users);
    }
    
    // Manual implementation
    public UserDto createUserWithManual(@Valid CreateUserRequest request) {
        User user = manualMapper.toEntity(request);
        User savedUser = userRepository.save(user);
        return manualMapper.toDto(savedUser);
    }
    
    public List<UserDto> getAllUsersWithManual() {
        List<User> users = userRepository.findAll();
        return manualMapper.toDtoList(users);
    }
    
    // Update methods
    public UserDto updateUserWithMapStruct(Long id, @Valid CreateUserRequest request) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        mapStructMapper.updateUserFromRequest(request, user);
        User updatedUser = userRepository.save(user);
        return mapStructMapper.toDto(updatedUser);
    }
    
    public UserDto updateUserWithModelMapper(Long id, @Valid CreateUserRequest request) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        modelMapper.updateUserFromRequest(request, user);
        User updatedUser = userRepository.save(user);
        return modelMapper.toDto(updatedUser);
    }
    
    public UserDto updateUserWithManual(Long id, @Valid CreateUserRequest request) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        manualMapper.updateUserFromRequest(request, user);
        User updatedUser = userRepository.save(user);
        return manualMapper.toDto(updatedUser);
    }
}
