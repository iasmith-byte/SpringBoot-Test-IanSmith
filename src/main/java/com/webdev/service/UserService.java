package com.webdev.service;

import com.webdev.models.entity.User;
import com.webdev.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void registerAdmin(String rawPassword) {
        User admin = new User();
        admin.setUsername("admin");
        admin.setRole("ROLE_ADMIN");

        String encodedPassword = passwordEncoder.encode(rawPassword);
        admin.setPassword(encodedPassword);

        userRepository.save(admin);
    }
}
