package com.gain.service;

import com.gain.model.User;
import com.gain.payload.dto.UserDTO;

import java.util.List;

public interface UserService {

    UserDTO getUserByEmail(String email);
    UserDTO getUserById(Long id);
   List<UserDTO> getAllUsers();


}
