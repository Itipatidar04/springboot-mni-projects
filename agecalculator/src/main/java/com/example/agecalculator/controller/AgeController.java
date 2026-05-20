package com.example.agecalculator.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.Period;

@Controller
public class AgeController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/calculate")
    public String calculateAge(@RequestParam("dob") String dob, Model model) {

        LocalDate birthDate = LocalDate.parse(dob);

        LocalDate currentDate = LocalDate.now();

        Period age = Period.between(birthDate, currentDate);

        String result = age.getYears() + " Years "
                + age.getMonths() + " Months "
                + age.getDays() + " Days";

        model.addAttribute("ageResult", result);

        return "index";
    }
}