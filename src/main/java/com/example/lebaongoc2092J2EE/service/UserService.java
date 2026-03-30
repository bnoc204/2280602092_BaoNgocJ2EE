package com.example.lebaongoc2092J2EE.service;

import com.example.lebaongoc2092J2EE.entity.User;
import com.example.lebaongoc2092J2EE.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public boolean register(String email, String password, String fullName) {
        // Check if email exists
        Optional<User> existingUser = userRepository.findByEmail(email);
        if (existingUser.isPresent()) {
            return false; // Email already exists
        }

        // Create new user
        User user = new User();
        user.setEmail(email);
        user.setPassword(password); // In production, use BCryptPasswordEncoder
        user.setName(fullName);
        
        userRepository.save(user);
        return true;
    }

    public Optional<User> login(String email, String password) {
        Optional<User> user = userRepository.findByEmail(email);
        if (user.isPresent() && user.get().getPassword().equals(password)) {
            return user;
        }
        return Optional.empty();
    }

    public Optional<User> getUserById(Integer id) {
        return userRepository.findById(id);
    }

    public User updateUser(Integer id, String fullName, String email) {
        Optional<User> user = userRepository.findById(id);
        if (user.isPresent()) {
            User existingUser = user.get();
            existingUser.setName(fullName);
            existingUser.setEmail(email);
            return userRepository.save(existingUser);
        }
        return null;
    }
}
