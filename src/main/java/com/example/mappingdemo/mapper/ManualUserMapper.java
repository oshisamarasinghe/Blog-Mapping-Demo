package com.example.mappingdemo.mapper;

import com.example.mappingdemo.dto.UserDto;
import com.example.mappingdemo.dto.CreateUserRequest;
import com.example.mappingdemo.entity.User;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ManualUserMapper {
    
    public User toEntity(CreateUserRequest request) {
        if (request == null) {
            return null;
        }
        
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setAge(request.getAge());
        user.setActive(request.getActive() != null ? request.getActive() : true);
        
        return user;
    }
    
    public UserDto toDto(User user) {
        if (user == null) {
            return null;
        }
        
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setAge(user.getAge());
        dto.setActive(user.getActive());
        
        return dto;
    }
    
    public List<UserDto> toDtoList(List<User> users) {
        if (users == null) {
            return null;
        }
        
        return users.stream()
            .map(this::toDto)
            .collect(Collectors.toList());
    }
    
    public void updateUserFromRequest(CreateUserRequest request, User user) {
        if (request == null || user == null) {
            return;
        }
        
        if (request.getName() != null) {
            user.setName(request.getName());
        }
        if (request.getEmail() != null) {
            user.setEmail(request.getEmail());
        }
        if (request.getAge() != null) {
            user.setAge(request.getAge());
        }
        if (request.getActive() != null) {
            user.setActive(request.getActive());
        }
    }
}
