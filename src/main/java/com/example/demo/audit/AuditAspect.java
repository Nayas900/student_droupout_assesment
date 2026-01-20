package com.example.demo.audit;

import com.example.demo.model.AuditLog;
import com.example.demo.repository.AuditLogRepository;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AuditAspect {

    private final AuditLogRepository auditLogRepository;

    public AuditAspect(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    @AfterReturning(
            "execution(* com.example.demo.controller.StudentController.*(..))")
    public void auditStudentActions(JoinPoint joinPoint) {

        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();

        String username = (auth != null && auth.isAuthenticated())
                ? auth.getName()
                : "SYSTEM";

        String action = joinPoint.getSignature().getName();
        String resource = "Student";

        AuditLog log = new AuditLog(username, action, resource);
        auditLogRepository.save(log);
    }
}
