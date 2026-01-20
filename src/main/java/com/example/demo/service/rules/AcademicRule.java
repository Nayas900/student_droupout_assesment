package com.example.demo.service.rules;

import com.example.demo.model.Student;
import org.springframework.stereotype.Component;

@Component
public class AcademicRule implements RiskRule {

    public int evaluate(Student student) {
        return student.getCgpa() < 6 ? 25 : 0;
    }


}
