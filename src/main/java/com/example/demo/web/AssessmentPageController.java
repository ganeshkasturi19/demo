package com.example.demo.web;

import com.example.demo.domain.Assessment;
import com.example.demo.domain.UserAccount;
import com.example.demo.repo.AssessmentRepository;
import com.example.demo.repo.UserAccountRepository;
import com.example.demo.service.TriageService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Controller
public class AssessmentPageController {
    private final AssessmentRepository assessmentRepository;
    private final UserAccountRepository userAccountRepository;
    private final TriageService triageService;

    public AssessmentPageController(AssessmentRepository assessmentRepository,
                                    UserAccountRepository userAccountRepository,
                                    TriageService triageService) {
        this.assessmentRepository = assessmentRepository;
        this.userAccountRepository = userAccountRepository;
        this.triageService = triageService;
    }

    @GetMapping("/assessments/phq9")
    public String phq9Page() {
        return "phq9";
    }

    @GetMapping("/assessments/history")
    public String assessmentHistory(Model model, Principal principal) {
        if (principal == null) {
            return "redirect:/login";
        }

        String username = principal.getName();
        UserAccount user = userAccountRepository.findByUsername(username).orElse(null);

        if (user == null) {
            model.addAttribute("assessments", Collections.emptyList());
            return "assessment-history";
        }

        List<Assessment> assessments = assessmentRepository.findByUserOrderByCreatedAtDesc(user);

        // Process assessments to extract scores and severity
        List<Map<String, Object>> processedAssessments = assessments.stream()
                .map(a -> {
                    String scoresJson = a.getScoresJson();
                    int total = Pattern.compile("=")
                            .splitAsStream(scoresJson)
                            .skip(1)         // skip the part before first '='
                            .map(s -> s.split("[,}]")[0])  // take substring before ',' or '}'
                            .mapToInt(Integer::parseInt)
                            .sum();
                    String severity = triageService.triagePhq9(total);

                    // Explicitly create a new HashMap with Object values
                    Map<String, Object> map = new HashMap<>();
                    map.put("createdAt", a.getCreatedAt());
                    map.put("type", a.getType());
                    map.put("totalScore", total);
                    map.put("severity", severity);
                    return map;
                })
                .collect(Collectors.toList());

        model.addAttribute("assessments", processedAssessments);
        return "assessment-history";
    }
}
