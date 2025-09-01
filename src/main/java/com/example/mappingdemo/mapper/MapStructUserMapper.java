package com.example.mappingdemo.mapper;

import com.example.mappingdemo.dto.UserDto;
import com.example.mappingdemo.dto.CreateUserRequest;
import com.example.mappingdemo.entity.User;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface MapStructUserMapper {
    
    @Mapping(target = "id", ignore = true)
    User toEntity(CreateUserRequest request);
    
    UserDto toDto(User user);
    
    List<UserDto> toDtoList(List<User> users);
    
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    void updateUserFromRequest(CreateUserRequest request, @MappingTarget User user);
}
