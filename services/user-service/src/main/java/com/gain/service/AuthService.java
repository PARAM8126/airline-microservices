package com.gain.service;

import com.gain.payload.dto.UserDTO;
import com.gain.payload.response.AuthResponse;

public interface AuthService {
    AuthResponse login(String email, String password);
    AuthResponse signup(UserDTO req);
}
