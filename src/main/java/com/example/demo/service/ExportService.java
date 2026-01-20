package com.example.demo.service;

import com.example.demo.model.RiskAssessment;
import com.example.demo.model.Student;
import com.example.demo.repository.RiskAssessmentRepository;
import com.example.demo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintWriter;
import java.util.List;
import java.util.Optional;

@Service
public class ExportService {

    private final StudentRepository studentRepo;
    private final RiskAssessmentRepository riskRepo;

    public ExportService(StudentRepository studentRepo,
                         RiskAssessmentRepository riskRepo) {
        this.studentRepo = studentRepo;
        this.riskRepo = riskRepo;
    }

    public ByteArrayInputStream exportStudentsToCSV() {

        List<Student> students = studentRepo.findAll();

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintWriter writer = new PrintWriter(out);

        // CSV Header
        writer.println("id,name,department,cgpa,attendance,riskScore,riskLevel");

        for (Student s : students) {

            Optional<RiskAssessment> risk =
                    riskRepo.findTopByStudentIdOrderByIdDesc(s.getId());

            int score = risk.map(RiskAssessment::getRiskScore).orElse(0);
            String level = risk.map(RiskAssessment::getRiskLevel).orElse("NA");

            writer.printf("%d,%s,%s,%.2f,%.2f,%d,%s%n",
                    s.getId(),
                    s.getName(),
                    s.getDepartment(),
                    s.getCgpa(),
                    s.getAttendance(),
                    score,
                    level);
        }

        writer.flush();
        return new ByteArrayInputStream(out.toByteArray());
    }
}
