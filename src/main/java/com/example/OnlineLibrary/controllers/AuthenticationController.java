package com.example.OnlineLibrary.controllers;

import com.example.OnlineLibrary.dto.AuthenticationResponse;
import com.example.OnlineLibrary.dto.LoginRequestDto;
import com.example.OnlineLibrary.dto.RegistrationRequestDto;
import com.example.OnlineLibrary.entity.User;
import com.example.OnlineLibrary.services.AuthenticationService;
import com.example.OnlineLibrary.services.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthenticationController {
    private final AuthenticationService authenticationService;

    private final UserService userService;

    public AuthenticationController(AuthenticationService authenticationService, UserService userService) {
        this.authenticationService = authenticationService;
        this.userService = userService;
    }
    @PostMapping("/registration")
    public ResponseEntity<?> registerUser(@RequestBody RegistrationRequestDto registrationRequestDto) {
        if(userService.existsByUsername(registrationRequestDto.getUsername())) {
            return ResponseEntity.badRequest().body("Username already exists");
        }
        authenticationService.register(registrationRequestDto);
        return ResponseEntity.ok("зарегистрирован");
    }
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginRequestDto loginRequestDto) {
        return ResponseEntity.ok(authenticationService.authenticate(loginRequestDto));
    }

    @PostMapping("/refresh_token")
    public ResponseEntity<AuthenticationResponse> refreshToken(HttpServletRequest request, HttpServletResponse response) {
        return authenticationService.refreshToken(request, response);
    }
}
