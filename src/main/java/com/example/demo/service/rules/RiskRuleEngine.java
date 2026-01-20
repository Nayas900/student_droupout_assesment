package com.example.demo.service.rules;

import com.example.demo.model.Student;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class RiskRuleEngine {

    private final List<RiskRule> rules;

    public RiskRuleEngine(List<RiskRule> rules) {
        this.rules = rules;
    }

    public int calculate(Student student) {
        return rules.stream()
                .mapToInt(rule -> rule.evaluate(student))
                .sum();
    }
}
