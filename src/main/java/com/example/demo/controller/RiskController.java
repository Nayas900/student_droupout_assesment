package com.example.demo.controller;

import com.example.demo.model.RiskAssessment;
import com.example.demo.service.RiskAssessmentService;
import com.example.demo.service.SchedulerTestService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/risk")
public class RiskController {

    private final RiskAssessmentService service;
    private final SchedulerTestService schedulerTestService;


    public RiskController(RiskAssessmentService service,
                          SchedulerTestService schedulerTestService) {
        this.service = service;
        this.schedulerTestService = schedulerTestService;
    }


    @PostMapping("/evaluate/{id}")
    public RiskAssessment evaluate(@PathVariable Long id) {
        return service.evaluate(id);
    }
    // 2️⃣ Get latest risk result
    @GetMapping("/latest/{studentId}")
    public RiskAssessment getLatestRisk(@PathVariable Long studentId) {
        return service.getLatestRisk(studentId);
    }

    // 3️⃣ Manual trigger for scheduler (TESTING)
    @PostMapping("/evaluate-all")
    public String evaluateAllStudentsManually() {

        schedulerTestService.runSchedulerOnce();
        return "Risk evaluation triggered for all students";
    }

    @GetMapping("/summary")
    public Map<String, Integer> getRiskSummary() {

        int high = service.countByRiskLevel("HIGH");
        int medium = service.countByRiskLevel("MEDIUM");
        int low = service.countByRiskLevel("LOW");

        return Map.of(
                "high", high,
                "medium", medium,
                "low", low
        );
    }



}