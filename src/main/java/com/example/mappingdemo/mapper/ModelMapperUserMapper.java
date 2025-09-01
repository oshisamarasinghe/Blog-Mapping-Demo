package com.example.mappingdemo.mapper;

import com.example.mappingdemo.dto.UserDto;
import com.example.mappingdemo.dto.CreateUserRequest;
import com.example.mappingdemo.entity.User;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ModelMapperUserMapper {
    
    private final ModelMapper modelMapper;
    
    public User toEntity(CreateUserRequest request) {
        return modelMapper.map(request, User.class);
    }
    
    public UserDto toDto(User user) {
        return modelMapper.map(user, UserDto.class);
    }
    
    public List<UserDto> toDtoList(List<User> users) {
        return users.stream()
            .map(this::toDto)
            .collect(Collectors.toList());
    }
    
    public void updateUserFromRequest(CreateUserRequest request, User user) {
        modelMapper.map(request, user);
    }
}
