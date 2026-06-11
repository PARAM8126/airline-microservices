package com.gain.service.impl;

import com.gain.mapper.UserMapper;
import com.gain.model.User;
import com.gain.payload.dto.UserDTO;
import com.gain.repository.UserRepository;
import com.gain.service.UserService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public UserDTO getUserByEmail(String email) {
        User user = userRepository.findByEmail(email);
        if (user == null) {
            throw new RuntimeException("User not found with email: " + email);
        }
        return UserMapper.toUserDTO(user);
    }

    @Override
    public UserDTO getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        return UserMapper.toUserDTO(user);
    }

    @Override
    public java.util.List<UserDTO> getAllUsers() {
        List<User> users = userRepository.findAll();
        return UserMapper.toUserDTO(users);
    }
}
