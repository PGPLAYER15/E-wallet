package com.marco.E_wallet.controller;

import com.marco.E_wallet.dto.LoginRequest;
import com.marco.E_wallet.model.Role;
import com.marco.E_wallet.model.User;
import com.marco.E_wallet.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final JwtService jwtService;
    // Aquí iría tu AuthService que valida contra la DB

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request) {

        User mockUser = new User();
        mockUser.setEmail(request.getEmail());
        mockUser.setPassword(request.getPassword());
        mockUser.setRole(Role.USER);

        String token = jwtService.generateToken(mockUser);

        return ResponseEntity.ok(token);
    }


}


