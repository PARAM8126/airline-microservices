package com.gain.mapper;

import com.gain.model.User;
import com.gain.payload.dto.UserDTO;

import java.util.List;
import java.util.stream.Collectors;

public class UserMapper {

    public static UserDTO toUserDTO(User user) {

        if (user == null) {
            return null;
        }

        return UserDTO.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .role(user.getRole())
                .lastLogin(user.getLastLogin())
                .build();
    }

    public static List<UserDTO> toUserDTO(
            List<User> users
    ) {

        return users.stream()
                .map(UserMapper::toUserDTO)
                .collect(Collectors.toList());
    }
}