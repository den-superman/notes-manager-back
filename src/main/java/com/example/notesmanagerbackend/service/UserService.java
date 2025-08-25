package com.example.notesmanagerbackend.service;

import com.example.notesmanagerbackend.model.User;
import com.example.notesmanagerbackend.repository.UserRepository;
import com.example.notesmanagerbackend.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired private UserRepository userRepository;
    @Autowired private JwtUtil jwtUtil;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public void register(User user){
        user.setPassword(encoder.encode(user.getPassword()));
        userRepository.save(user);
    }

    public String login(String email, String password){
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        if(encoder.matches(password, user.getPassword())){
            return jwtUtil.generateToken(user.getId());
        }
        throw new RuntimeException("Invalid credentials");
    }
}
