package com.example.demo.web;

import com.example.demo.domain.Assessment;
import com.example.demo.domain.UserAccount;
import com.example.demo.repo.AssessmentRepository;
import com.example.demo.repo.UserAccountRepository;
import com.example.demo.service.TriageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Map;

@RestController
@RequestMapping("/api/assessments")
public class AssessmentRestController {
    private final AssessmentRepository assessmentRepository;
    private final UserAccountRepository userAccountRepository;
    private final TriageService triageService;

    public AssessmentRestController(AssessmentRepository assessmentRepository,
                                    UserAccountRepository userAccountRepository,
                                    TriageService triageService) {
        this.assessmentRepository = assessmentRepository;
        this.userAccountRepository = userAccountRepository;
        this.triageService = triageService;
    }

    @PostMapping("/phq9")
    public ResponseEntity<Map<String, Object>> submitPhq9(@RequestBody Map<String, Integer> answers,
                                                           Principal principal) {
        String username = principal != null ? principal.getName() : "guest";
        UserAccount user = userAccountRepository.findByUsername(username)
                .orElseGet(() -> {
                    UserAccount u = new UserAccount();
                    u.setUsername(username);
                    return userAccountRepository.save(u);
                });
        int total = answers.values().stream().mapToInt(Integer::intValue).sum();
        String severity = triageService.triagePhq9(total);

        Assessment a = new Assessment();
        a.setUser(user);
        a.setType("PHQ9");
        a.setScoresJson(answers.toString());
        assessmentRepository.save(a);

        return ResponseEntity.ok(Map.of("total", total, "severity", severity));
    }
}