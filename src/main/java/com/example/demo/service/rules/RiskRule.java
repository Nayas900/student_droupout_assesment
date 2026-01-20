package com.example.demo.service.rules;

import com.example.demo.model.Student;

public interface RiskRule {
    int evaluate(Student student);
}