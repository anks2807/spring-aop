package com.tothenew.spring_aop.aspect;

import org.aspectj.lang.annotation.Pointcut;

public class CommonPointCutConfig {

    @Pointcut("execution(* com.tothenew.spring_aop.service.*.*(..))")
    public void commonPointCutConfig() {
    }

    @Pointcut("bean(*Service*)")
    public void commonPointCutConfigByBean() {
    }
}
