package com.example.student_registration.Service;

import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.student_registration.Entity.User;
import com.example.student_registration.Repository.UserRepository;

@Service
public class Userservice {

    @Autowired
    private UserRepository userrepository;

    @Autowired
    private Emailservice emailservice;

    
    public String register(User user) {

        // Generate token
        String token = UUID.randomUUID().toString();
        user.setVerificationToken(token);
        user.setVerified(false);
        userrepository.save(user);
        emailservice.sendverificationlink(user.getEmail(), token);
         return "Check your email for verification link";
    }

   
    public String verificationlink(String token) {
        Optional<User> optionalUser = userrepository.findByVerificationToken(token);

        if (optionalUser.isEmpty()) {
            return "Invalid or expired verification link";
        }

        User user = optionalUser.get();
        user.setVerified(true);
        user.setVerificationToken(token);
         userrepository.save(user);

        return "Account created successfully after verification";
    }

   
    public String login(User userInput) {

        Optional<User> optionalUser = userrepository.findByEmail(userInput.getEmail());

        if (optionalUser.isEmpty()) {
            return "User not found!";
        }

        User dbUser = optionalUser.get();

        if (!dbUser.isVerified()) {
            return "Please verify your email before login.";
        }

        if (!dbUser.getPassword().equals(userInput.getPassword())) {
            return "Invalid password!";
        }

        return "Login successful!";
    }
}
