package com.tothenew.spring_aop.aspect;

import com.tothenew.spring_aop.model.Employee;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
@Slf4j
public class LoggingAspect {


    @Before("com.tothenew.spring_aop.aspect.CommonPointCutConfig.commonPointCutConfigByBean()")
    public void logBeforeMethod(JoinPoint joinPoint) {
        log.info("Method is called : {}", joinPoint.getSignature().getName());
        log.info("Arguments of the methods : {}", joinPoint.getArgs().length > 0 && joinPoint.getArgs()[0] instanceof Employee ? ((Employee) joinPoint.getArgs()[0]).toString() : "");
    }


    @AfterReturning(pointcut = "com.tothenew.spring_aop.aspect.CommonPointCutConfig.commonPointCutConfigByBean()", returning = "result")
    public void logAfterReturnMethod(JoinPoint joinPoint, Object result) {
        log.info("Method is called After retuning the value : {}", joinPoint.getSignature().getName());
        log.info("returned value from the method : {}", result);
    }

    @AfterThrowing(pointcut = "com.tothenew.spring_aop.aspect.CommonPointCutConfig.commonPointCutConfigByBean()", throwing = "throwable")
    public void logAfterReturnMethod(JoinPoint joinPoint, Throwable throwable) {
        log.info("Method is called After retuning the value : {}", joinPoint.getSignature().getName());
        log.info("exception thrown from the method : {}", throwable.getLocalizedMessage());
    }
}
