package com.example.it211_session07_bai2.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {
    private String currentUserRole = "VIP";
    @Before("execution(* com.example.it211_session07_bai2.service.ProductService.add*(..))")
    public void verifyUser(JoinPoint joinPoint) {
        if (!"ADMIN".equals(currentUserRole)) {
            throw new RuntimeException("TRUY CẬP BỊ TỪ CHỐI - User không có quyền ADMIN");
        }
    }
}