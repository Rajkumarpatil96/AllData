package com.example.secureupload.controller;

import com.example.secureupload.config.JwtProvider;
import com.example.secureupload.dto.LoginRequest;
import com.example.secureupload.dto.LoginResponse;
import com.example.secureupload.entity.AppUser;
import com.example.secureupload.entity.Role;
import com.example.secureupload.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtProvider jwtProvider;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AuthenticationManager authManager, JwtProvider jwtProvider, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.authManager = authManager;
        this.jwtProvider = jwtProvider;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // bootstrap an admin user for testing
    @PostConstruct
    public void initUsers() {
        if (userRepository.findByUsername("admin").isEmpty()) {
            AppUser u = new AppUser();
            u.setUsername("admin");
            u.setPassword(passwordEncoder.encode("adminpass"));
            Role r = new Role();
            r.setName("ROLE_ADMIN");
            Set<Role> roles = new HashSet<>();
            roles.add(r);
            u.setRoles(roles);
            userRepository.save(u);
        }
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        var auth = authManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
        var token = jwtProvider.generateToken(request.getUsername());
        return new LoginResponse(token);
    }
}
