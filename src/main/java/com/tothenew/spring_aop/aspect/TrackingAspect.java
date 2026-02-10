package com.tothenew.spring_aop.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Component
@Aspect
@Slf4j
public class TrackingAspect {

    @Around("com.tothenew.spring_aop.aspect.CommonPointCutConfig.commonPointCutConfig()")
    public Object trackingTime(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        Object object = null;
        try {
            object = proceedingJoinPoint.proceed();
        } catch (Exception e) {
            log.error("Exception in method {}: {}", proceedingJoinPoint.getSignature(), e.getLocalizedMessage());
            throw e;
        }

        long endTime = System.currentTimeMillis();
        log.info("Time taken by {} is {} ms", proceedingJoinPoint.getSignature(), (endTime - startTime));
        return object;
    }
}
