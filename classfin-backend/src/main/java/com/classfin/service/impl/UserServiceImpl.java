package com.classfin.service.impl;

import com.classfin.dto.request.UserRequest;
import com.classfin.dto.response.UserResponse;
import com.classfin.entity.User;
import com.classfin.mapper.UserMapper;
import com.classfin.repository.UserRepository;
import com.classfin.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository=userRepository;
        this.passwordEncoder=passwordEncoder;
    }

    @Override
    @Transactional
    public UserResponse registerUser(UserRequest request){

        // Check whether email already exists
        if (userRepository.existsByPhoneNumber(request.getPhoneNumber())){
            throw new IllegalArgumentException("Phone Number is already registered");
        }

        if (userRepository.existsByEmail(request.getEmail())){
            throw new IllegalArgumentException("Email is already registered");
        }

        if (userRepository.existsByUsername(request.getUsername())){
            throw new IllegalArgumentException("Username '" + request.getUsername() + "' already exist, try different one.");
        }

        // Convert request DTO into entity
        User user= UserMapper.toEntity(request);

        // Hash the password
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        // Save User in Database
        User savedUser = userRepository.save(user);

        // Convert entity into response DTO
        return UserMapper.toResponse(savedUser);
    }
}
