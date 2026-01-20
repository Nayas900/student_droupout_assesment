package com.example.demo.service;


import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class SchedulerTestService {
    private static final Logger log =
            LoggerFactory.getLogger(SchedulerTestService.class);


    private final StudentRepository studentRepository;
    private final RiskAssessmentService riskService;

    public SchedulerTestService(StudentRepository studentRepository,
                                RiskAssessmentService riskService) {
        this.studentRepository = studentRepository;
        this.riskService = riskService;
    }

    public void runSchedulerOnce() {

        log.info("Manual scheduler triggered");

        List<Student> students = studentRepository.findAll();

        for (Student student : students) {
            try {
                riskService.evaluate(student.getId());
                log.info("Risk evaluated for student id {}", student.getId());
            } catch (Exception e) {
                log.error("Manual scheduler failed for student id {}", student.getId(), e);
            }
        }

        log.info("Manual scheduler completed");
    }

}
