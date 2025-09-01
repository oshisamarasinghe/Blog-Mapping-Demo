package com.example.mappingdemo.controller;

import com.example.mappingdemo.dto.UserDto;
import com.example.mappingdemo.dto.CreateUserRequest;
import com.example.mappingdemo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    
    private final UserService userService;
    
    // MapStruct endpoints
    @PostMapping("/mapstruct")
    public ResponseEntity<UserDto> createUserWithMapStruct(@Valid @RequestBody CreateUserRequest request) {
        UserDto user = userService.createUserWithMapStruct(request);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }
    
    @GetMapping("/mapstruct")
    public ResponseEntity<List<UserDto>> getAllUsersWithMapStruct() {
        List<UserDto> users = userService.getAllUsersWithMapStruct();
        return ResponseEntity.ok(users);
    }

    
    // ModelMapper endpoints
    @PostMapping("/modelmapper")
    public ResponseEntity<UserDto> createUserWithModelMapper(@Valid @RequestBody CreateUserRequest request) {
        UserDto user = userService.createUserWithModelMapper(request);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }
    
    @GetMapping("/modelmapper")
    public ResponseEntity<List<UserDto>> getAllUsersWithModelMapper() {
        List<UserDto> users = userService.getAllUsersWithModelMapper();
        return ResponseEntity.ok(users);
    }
    

    // Manual mapping endpoints
    @PostMapping("/manual")
    public ResponseEntity<UserDto> createUserWithManual(@Valid @RequestBody CreateUserRequest request) {
        UserDto user = userService.createUserWithManual(request);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }
    
    @GetMapping("/manual")
    public ResponseEntity<List<UserDto>> getAllUsersWithManual() {
        List<UserDto> users = userService.getAllUsersWithManual();
        return ResponseEntity.ok(users);
    }
    

}
