package com.foodiefix.service;

import com.foodiefix.dto.AuthRequestDto;
import com.foodiefix.dto.AuthResponseDto;
import com.foodiefix.dto.UserResponseDto;
import com.foodiefix.entity.SystemUser;
import com.foodiefix.exception.UnauthorizedException;
import com.foodiefix.repository.SystemUserRepository;
import com.foodiefix.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuthService {

    private final SystemUserRepository systemUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(SystemUserRepository systemUserRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.systemUserRepository = systemUserRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public SystemUser register(SystemUser request) {
        systemUserRepository.findByUsername(request.getUsername()).ifPresent(u -> {
            throw new com.foodiefix.exception.BusinessValidationException("Username already exists: " + request.getUsername());
        });
        request.setPassword(passwordEncoder.encode(request.getPassword()));
        return systemUserRepository.save(request);
    }

    public List<UserResponseDto> listUsers() {
        return systemUserRepository.findAll().stream()
                .map(u -> new UserResponseDto(u.getId(), u.getUsername(), u.getFullName(), u.getRole()))
                .collect(Collectors.toList());
    }

    public AuthResponseDto login(AuthRequestDto request) {
        SystemUser user = systemUserRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new UnauthorizedException("Invalid username or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new UnauthorizedException("Invalid username or password");
        }

        String token = jwtUtil.generateToken(user.getUsername(), user.getRole().name());
        return new AuthResponseDto(token, user.getUsername(), user.getRole(), user.getFullName());
    }
}
