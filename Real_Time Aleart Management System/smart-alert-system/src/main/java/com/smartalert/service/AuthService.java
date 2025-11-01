package com.smartalert.service;

import com.smartalert.entity.User;
import com.smartalert.repository.UserRepository;
import com.smartalert.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private PasswordEncoder passwordEncoder;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public String register(User user) {
        // use Optional to check email
        Optional<User> existingUser = userRepository.findByEmail(user.getEmail());
        if (existingUser.isPresent()) {
            return "Email already registered";
        }

        user.setPassword(encoder.encode(user.getPassword()));
        userRepository.save(user);
        return "User registered successfully";
    }

    public String login(User request) {
        Optional<User> existing = userRepository.findByEmail(request.getEmail());
        if (existing.isEmpty()) {
            return "Invalid credentials";
        }

        User dbUser = existing.get();
        if (!encoder.matches(request.getPassword(), dbUser.getPassword())) {
            return "Invalid credentials";
        }

        // ✅ generate JWT token using JwtUtil
        return jwtUtil.generateToken(dbUser.getEmail());
    }

    public User getProfile(String token) {
        if (token == null) return null;

        String raw = token.replace("Bearer ", "");
        if (!jwtUtil.validateToken(raw)) return null;

        String email = jwtUtil.extractUsername(raw);
        return userRepository.findByEmail(email).orElse(null);
    }
}
