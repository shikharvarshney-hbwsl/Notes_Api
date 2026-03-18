package com.notesapiapplication.notesApiApplication.service;

import com.notesapiapplication.notesApiApplication.entity.User;
import com.notesapiapplication.notesApiApplication.exception.UserAlreadyExistsException;
import com.notesapiapplication.notesApiApplication.repository.UserRepository;
import com.notesapiapplication.notesApiApplication.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public void register(String username, String password){
        if(userRepository.findByUsername(username).isPresent()) {
            throw new UserAlreadyExistsException("User Already Exist.");
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));

        userRepository.save(user);
    }

    public String login(String username, String password) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Invalid username or password"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid username or password");
        }

        return jwtUtil.generateToken(username);
    }
}
