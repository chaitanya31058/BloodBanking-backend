// src/main/java/com/example/departmentapi/controller/UserController.java
package com.example.departmentapi;

import com.example.departmentapi.User;
import com.example.departmentapi.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/signup")
    public String registerUser(@RequestBody User user) {
        System.out.println("Received signup request: " + user.getEmail());

        if (userRepository.existsByEmail(user.getEmail())) {
            return "Error: Email already registered";
        }

        userRepository.save(user);
        return "User registered successfully";
    }
}
