package com.webdev;

import com.webdev.repository.UserRepository;
import com.webdev.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@CrossOrigin(origins = "http://localhost:4200")
public class DemoApplication {

    public static void main(String[] args) {SpringApplication.run(DemoApplication.class, args);
    }

    // Move this INSIDE the DemoApplication curly braces
    @Bean
    CommandLineRunner init(UserService userService, UserRepository userRepository) {
        return args -> {
            // Only create the admin if the table is empty
            if (userRepository.findByUsername("admin") == null) {
                userService.registerAdmin("admin123");
                System.out.println("Admin user created: admin / admin123");
            }
        };
    }
} // This is the final closing brace for the class