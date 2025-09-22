package com.example.demo.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AssessmentPageController {

    @GetMapping("/assessments/phq9")
    public String phq9Page() {
        return "phq9";
    }
}