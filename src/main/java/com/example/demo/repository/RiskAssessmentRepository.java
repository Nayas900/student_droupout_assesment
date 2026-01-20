package com.example.demo.repository;

import com.example.demo.model.RiskAssessment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
public interface RiskAssessmentRepository
        extends JpaRepository<RiskAssessment, Long> {

    Optional<RiskAssessment> findTopByStudentIdOrderByIdDesc(Long studentId);
    Page<RiskAssessment> findByRiskLevel(String riskLevel, Pageable pageable);
    int countByRiskLevel(String riskLevel);

}

