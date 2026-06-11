package com.capstone.ebookstore.service;

import com.capstone.ebookstore.dto.auth.*;
import com.capstone.ebookstore.entity.Role;
import com.capstone.ebookstore.entity.User;
import com.capstone.ebookstore.exception.BadRequestException;
import com.capstone.ebookstore.exception.UnauthorizedException;
import com.capstone.ebookstore.repository.UserRepository;
import com.capstone.ebookstore.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;

    public AuthResponse register(
            RegisterRequest request) {

        if(userRepository.existsByEmail(
                request.getEmail())) {

            throw new BadRequestException(
                    "Email already registered"
            );
        }

        User user = User.builder()

                .username(
                        request.getUsername()
                )

                .email(
                        request.getEmail()
                )

                .password(
                        passwordEncoder.encode(
                                request.getPassword()
                        )
                )

                .role(
                        Role.ROLE_USER
                )

                .rewardPoints(0)

                .build();

        userRepository.save(user);

        String token =
                jwtService.generateToken(
                        user.getEmail()
                );

        return AuthResponse.builder()

                .token(token)

                .email(
                        user.getEmail()
                )

                .username(
                        user.getUsername()
                )

                .build();
    }

    public AuthResponse login(
            LoginRequest request) {

        User user =
                userRepository
                        .findByEmail(
                                request.getEmail()
                        )
                        .orElseThrow(
                                () ->
                                        new UnauthorizedException(
                                                "Invalid credentials"
                                        )
                        );

        boolean matches =
                passwordEncoder.matches(
                        request.getPassword(),
                        user.getPassword()
                );

        if(!matches) {

            throw new UnauthorizedException(
                    "Invalid credentials"
            );
        }

        String token =
                jwtService.generateToken(
                        user.getEmail()
                );

        return AuthResponse.builder()

                .token(token)

                .email(
                        user.getEmail()
                )

                .username(
                        user.getUsername()
                )

                .build();
    }
}