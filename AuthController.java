package com.example.feedback.controller;

import com.example.feedback.model.User;
import com.example.feedback.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepository;


    @PostMapping("/saveUser")
    public String saveUser(@ModelAttribute User user) {

        userRepository.save(user);

        return "redirect:/";
    }


    @PostMapping("/loginUser")
    public String loginUser(@RequestParam String username,
                            @RequestParam String password) {

        User user =
                userRepository.findByUsernameAndPassword(username,
                        password);

        if(user != null) {

            return "redirect:/feedback";
        }

        else {

            return "redirect:/";
        }
    }
}