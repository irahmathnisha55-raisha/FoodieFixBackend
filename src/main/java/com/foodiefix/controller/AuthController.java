package com.foodiefix.controller;

import com.foodiefix.dto.AuthRequestDto;
import com.foodiefix.dto.AuthResponseDto;
import com.foodiefix.dto.UserResponseDto;
import com.foodiefix.entity.SystemUser;
import com.foodiefix.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping(value = "/register")
    public ResponseEntity<SystemUser> register(@RequestBody SystemUser request) {
        SystemUser created = authService.register(request);
        return new ResponseEntity<>(created, HttpStatus.OK);
    }

    @PostMapping(value = "/login")
    public ResponseEntity<AuthResponseDto> login(@RequestBody AuthRequestDto request) {
        AuthResponseDto response = authService.login(request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping(value = "/users")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<List<UserResponseDto>> listUsers() {
        return new ResponseEntity<>(authService.listUsers(), HttpStatus.OK);
    }
}
