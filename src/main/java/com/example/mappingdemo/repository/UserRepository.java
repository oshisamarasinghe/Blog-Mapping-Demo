package com.example.mappingdemo.repository;

import com.example.mappingdemo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    List<User> findByActiveTrue();
    
    List<User> findByNameContainingIgnoreCase(String name);
}
