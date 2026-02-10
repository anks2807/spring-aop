package com.tothenew.spring_aop.aspect;

import com.tothenew.spring_aop.annotations.PreAuthorization;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Aspect
@Component
@Slf4j
public class AuthorizationAspect {
    @Before("@annotation(preAuthorization)")
    public void validateRoles(JoinPoint joinPoint, PreAuthorization preAuthorization) {
        List<String> allowedRoles = Arrays.stream(preAuthorization.values()).toList();
        MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();
        String[] parameterNames = methodSignature.getParameterNames();

        String role = null;
        for (int i = 0; i < parameterNames.length; i++) {
            if ("role".equals(parameterNames[i])) {
                role = (String) joinPoint.getArgs()[i];
                break;
            }
        }
        if (!allowedRoles.contains(role)) {
            throw new RuntimeException("Unauthorized: Role " + role + " is not allowed to access this method.");
        }
        log.info("Authorization successful for role: {}", role);
    }
}
