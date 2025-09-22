package com.example.departmentapi;

import com.example.departmentapi.User;
import com.example.departmentapi.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/login")
@CrossOrigin(origins = "http://localhost:3000")
public class LoginController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/signup")
    public String registerUser(@RequestBody User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            return "Error: Email already exists";
        }
        userRepository.save(user);
        return "User registered successfully";
    }

    @PostMapping("/signin")
    public String loginUser(@RequestBody User loginUser) {
        User user = userRepository.findByEmailAndPassword(loginUser.getEmail(), loginUser.getPassword());
        if (user != null) {
            return "Login successful";
        } else {
            return "Invalid email or password";
        }
    }
}
