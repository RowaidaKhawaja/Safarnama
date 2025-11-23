package com.safarnama.app.controller;

import com.safarnama.app.dto.*;
import com.safarnama.app.model.User;
import com.safarnama.app.repository.UserRepository;
import com.safarnama.app.config.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authManager;
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    @PostMapping("/register")
    public Jwtresponse register(@RequestBody RegisterRequest req) {
        if (userRepository.findByEmail(req.email()).isPresent())
            throw new RuntimeException("Email exists");
        User u = User.builder()
                .name(req.name())
                .email(req.email())
                .password(encoder.encode(req.password()))
                .role(req.role() == null ? User.Role.USER : req.role())
                .build();
        userRepository.save(u);
        String token = jwtUtil.generateToken(u);
        return new Jwtresponse(token);
    }

    @PostMapping("/login")
    public Jwtresponse login(@RequestBody LoginRequest req) {
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.email(), req.password()));
        var user = userRepository.findByEmail(req.email()).orElseThrow();
        return new Jwtresponse(jwtUtil.generateToken(user));
    }
}