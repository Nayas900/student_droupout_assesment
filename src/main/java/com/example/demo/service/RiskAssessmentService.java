package com.example.demo.service;

import com.example.demo.exception.StudentNotFoundException;
import com.example.demo.model.RiskAssessment;
import com.example.demo.model.Student;
import com.example.demo.repository.RiskAssessmentRepository;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.rules.RiskRuleEngine;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RiskAssessmentService {

    private final StudentRepository studentRepo;
    private final RiskAssessmentRepository riskRepo;
    private final RiskRuleEngine engine;

    public RiskAssessmentService(StudentRepository studentRepo,
                                 RiskAssessmentRepository riskRepo,
                                 RiskRuleEngine engine) {
        this.studentRepo = studentRepo;
        this.riskRepo = riskRepo;
        this.engine = engine;
    }

    public RiskAssessment evaluate(Long studentId) {

        Student student = studentRepo.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException(studentId));

        int score = engine.calculate(student);
        String level = score >= 60 ? "HIGH" :
                score >= 30 ? "MEDIUM" : "LOW";

        // Check if a risk already exists for this student
        Optional<RiskAssessment> existing =
                riskRepo.findTopByStudentIdOrderByIdDesc(studentId);

        RiskAssessment r;

        if (existing.isPresent()) {
            // 🔄 UPDATE existing record
            r = existing.get();
            r.setRiskScore(score);
            r.setRiskLevel(level);
        } else {
            // ➕ First time → create new record
            r = new RiskAssessment();
            r.setStudent(student);
            r.setRiskScore(score);
            r.setRiskLevel(level);
        }

        return riskRepo.save(r);
    }

    public RiskAssessment getLatestRisk(Long studentId) {

        if (!studentRepo.existsById(studentId)) {
            throw new StudentNotFoundException(studentId);
        }

        return riskRepo.findTopByStudentIdOrderByIdDesc(studentId)
                .orElse(null);
    }
    public int countByRiskLevel(String level) {
        return riskRepo.countByRiskLevel(level);
    }


}