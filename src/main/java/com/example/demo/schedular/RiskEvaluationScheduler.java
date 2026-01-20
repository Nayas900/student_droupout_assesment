package com.example.demo.schedular;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.RiskAssessmentService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Component
public class RiskEvaluationScheduler {
    private static final Logger log =
            LoggerFactory.getLogger(RiskEvaluationScheduler.class);

    private final StudentRepository studentRepository;
    private final RiskAssessmentService riskService;

    public RiskEvaluationScheduler(StudentRepository studentRepository,
                                   RiskAssessmentService riskService) {
        this.studentRepository = studentRepository;
        this.riskService = riskService;
    }

    // Runs every 1 minute
    @Scheduled(fixedRate = 60000)
    public void evaluateAllStudents() {

        log.info("Scheduler started: evaluating all students");

        List<Student> students = studentRepository.findAll();

        for (Student student : students) {
            try {
                riskService.evaluate(student.getId());
                log.info("Risk evaluated for student id {}", student.getId());
            } catch (Exception e) {
                log.error("Risk evaluation failed for student id {}", student.getId(), e);
            }
        }

        log.info("Scheduler finished");
    }

}