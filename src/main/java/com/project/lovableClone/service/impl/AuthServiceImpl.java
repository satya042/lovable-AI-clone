package com.project.lovableClone.service.impl;

import com.project.lovableClone.dto.auth.AuthResponse;
import com.project.lovableClone.dto.auth.LoginRequest;
import com.project.lovableClone.dto.auth.SignupRequest;
import com.project.lovableClone.entity.User;
import com.project.lovableClone.exception.BadRequestException;
import com.project.lovableClone.mapper.UserMapper;
import com.project.lovableClone.repository.UserRepository;
import com.project.lovableClone.security.AuthUtil;
import com.project.lovableClone.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthUtil authUtil;
    private final AuthenticationManager authenticationManager;

    @Override
    public AuthResponse signup(SignupRequest request) {
        userRepository.findByUsername(request.username()).ifPresent(user -> {
            throw new BadRequestException("User already exists with username: "+ request.username());
        });

        User user = userMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(request.password()));
        userRepository.save(user);
        String token = authUtil.generateToken(user);
        return new AuthResponse(token, userMapper.toUserProfileResponse(user));
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password())
        );

        User user = (User) authentication.getPrincipal();
        String token = authUtil.generateToken(user);
        return new AuthResponse(token, userMapper.toUserProfileResponse(user));
    }
}
