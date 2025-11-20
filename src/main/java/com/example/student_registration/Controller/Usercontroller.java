package com.example.student_registration.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.student_registration.Entity.User;

import com.example.student_registration.Service.Userservice;



@RestController
@RequestMapping("/api")
public class Usercontroller {
       @Autowired
	   Userservice userservice;
       
       @PostMapping("/register")
       public String register(@RequestBody User user) {
    	   return  userservice.register(user);
       }
       @GetMapping("/verify")
       public String verify(@RequestParam String token) {
    	   return userservice.verificationlink(token);
       }
       @PostMapping("/login")
       public String login(@RequestBody User user) {
    	   return userservice.login(user);
       }
	  
}


