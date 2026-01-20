package com.example.demo.service.rules;

import com.example.demo.model.Student;
import org.springframework.stereotype.Component;

@Component
public class AttendanceRule implements RiskRule {

    public int evaluate(Student student) {
        return student.getAttendance() < 60 ? 30 : 0;
    }



}

