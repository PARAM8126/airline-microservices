package com.gain.service.impl;

import com.gain.config.JwtProvider;
import com.gain.enums.UserRole;
import com.gain.mapper.UserMapper;
import com.gain.model.User;
import com.gain.payload.dto.UserDTO;
import com.gain.payload.response.AuthResponse;
import com.gain.repository.UserRepository;
import com.gain.service.AuthService;
import com.gain.service.CustomUserDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;
    private final CustomUserDetailsService customUserDetailsService;

    @Override
    public AuthResponse signup(UserDTO req) {

        User existingUser =
                userRepository.findByEmail(req.getEmail());

        if (existingUser != null) {
            throw new RuntimeException("Email already registered");
        }

        if (req.getRole() == UserRole.ROLE_SYSTEM_ADMIN) {
            throw new RuntimeException(
                    "Cannot register as SYSTEM_ADMIN"
            );
        }

        User createdUser = User.builder()
                .fullName(req.getFullName())
                .email(req.getEmail())
                .password(
                        passwordEncoder.encode(
                                req.getPassword()
                        )
                )
                .phone(req.getPhone())
                .role(req.getRole())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .lastLogin(LocalDateTime.now())
                .build();

        User savedUser =
                userRepository.save(createdUser);

        Authentication authentication =
                new UsernamePasswordAuthenticationToken(
                        savedUser.getEmail(),
                        savedUser.getPassword()
                );

        SecurityContextHolder
                .getContext()
                .setAuthentication(authentication);

        String jwt =
                jwtProvider.generateToken(
                        authentication,
                        savedUser.getId()
                );

        AuthResponse response =
                new AuthResponse();

        response.setTitle(
                "Welcome " + savedUser.getFullName()
        );

        response.setMessage(
                "Registration successful"
        );

        response.setJwt(jwt);

        response.setUser(
                UserMapper.toUserDTO(savedUser)
        );

        return response;
    }

    @Override
    public AuthResponse login(
            String email,
            String password
    ) {

        Authentication authentication =
                authenticate(email, password);

        SecurityContextHolder
                .getContext()
                .setAuthentication(authentication);

        User user =
                userRepository.findByEmail(email);

        String jwt =
                jwtProvider.generateToken(
                        authentication,
                        user.getId()
                );

        user.setLastLogin(
                LocalDateTime.now()
        );

        userRepository.save(user);

        AuthResponse response =
                new AuthResponse();

        response.setTitle(
                "Login Successful"
        );

        response.setMessage(
                "Welcome Back " +
                        user.getFullName()
        );

        response.setJwt(jwt);

        response.setUser(
                UserMapper.toUserDTO(user)
        );

        return response;
    }

    private Authentication authenticate(
            String email,
            String password
    ) {

        UserDetails userDetails =
                customUserDetailsService
                        .loadUserByUsername(email);

        // loadUserByUsername will throw UsernameNotFoundException if user not found

        if (!passwordEncoder.matches(
                password,
                userDetails.getPassword()
        )) {

            throw new RuntimeException(
                    "Invalid Password"
            );
        }

        return new UsernamePasswordAuthenticationToken(
                userDetails,
                null,
                userDetails.getAuthorities()
        );
    }
}