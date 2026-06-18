package com.example.passwordchecker.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PasswordController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/check")
    public String checkPassword(

            @RequestParam String password,
            Model model) {

        int score = 0;

        if(password.length() >= 8){
            score++;
        }

        if(password.matches(".*[A-Z].*")){
            score++;
        }

        if(password.matches(".*[0-9].*")){
            score++;
        }

        if(password.matches(".*[^a-zA-Z0-9].*")){
            score++;
        }

        String strength;
        String color;

        if(score <= 1){
            strength = "Weak Password ❌";
            color = "red";
        }
        else if(score <= 3){
            strength = "Medium Password ⚠️";
            color = "orange";
        }
        else{
            strength = "Strong Password ✅";
            color = "green";
        }

        model.addAttribute("password", password);
        model.addAttribute("strength", strength);
        model.addAttribute("color", color);

        return "index";
    }
}