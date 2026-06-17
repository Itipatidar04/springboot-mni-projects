package com.example.sgpacalculator.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class SGPAController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/calculate")
    public String calculate(

            @RequestParam int toc1,
            @RequestParam int toc2,
            @RequestParam int toc3,

            @RequestParam int sc1,
            @RequestParam int sc2,
            @RequestParam int sc3,

            @RequestParam int ect1,
            @RequestParam int ect2,
            @RequestParam int ect3,

            @RequestParam int dmw1,
            @RequestParam int dmw2,
            @RequestParam int dmw3,

            @RequestParam int mwc1,
            @RequestParam int mwc2,
            @RequestParam int mwc3,

            Model model
    ) {

        int tocTotal = toc1 + toc2 + toc3;
        int scTotal = sc1 + sc2 + sc3;
        int ectTotal = ect1 + ect2 + ect3;
        int dmwTotal = dmw1 + dmw2 + dmw3;
        int mwcTotal = mwc1 + mwc2 + mwc3;

        int grandTotal = tocTotal + scTotal + ectTotal + dmwTotal + mwcTotal;

        double percentage = Math.round(((grandTotal / 500.0) * 100) * 100.0) / 100.0;

        double sgpa = Math.round((percentage / 9.5) * 100.0) / 100.0;

        model.addAttribute("tocTotal", tocTotal);
        model.addAttribute("scTotal", scTotal);
        model.addAttribute("ectTotal", ectTotal);
        model.addAttribute("dmwTotal", dmwTotal);
        model.addAttribute("mwcTotal", mwcTotal);

        model.addAttribute("grandTotal", grandTotal);
        model.addAttribute("percentage", percentage);
        model.addAttribute("sgpa", sgpa);

        model.addAttribute("toc1", toc1);
        model.addAttribute("toc2", toc2);
        model.addAttribute("toc3", toc3);

        model.addAttribute("sc1", sc1);
        model.addAttribute("sc2", sc2);
        model.addAttribute("sc3", sc3);

        model.addAttribute("ect1", ect1);
        model.addAttribute("ect2", ect2);
        model.addAttribute("ect3", ect3);

        model.addAttribute("dmw1", dmw1);
        model.addAttribute("dmw2", dmw2);
        model.addAttribute("dmw3", dmw3);

        model.addAttribute("mwc1", mwc1);
        model.addAttribute("mwc2", mwc2);
        model.addAttribute("mwc3", mwc3);

        return "index";
    }
}