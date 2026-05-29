package com.logesh.spring_boot_rest.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* com.logesh.spring_boot_rest.service.JobService.getAllJobPosts(..))")
    public void logMethodCalled(JoinPoint joinPoint)
    {
        logger.info("---Method Called " + joinPoint.getSignature().getName()+"---");
    }

    @After("execution(* com.logesh.spring_boot_rest.service.JobService.getAllJobPosts(..))")
    public void logMethodExecuted(JoinPoint joinPoint)
    {
        logger.info("---Method Executed " + joinPoint.getSignature().getName()+"---");
    }

    @AfterThrowing("execution(* com.logesh.spring_boot_rest.service.JobService.getAllJobPosts(..))")
    public void logMethodError(JoinPoint joinPoint)
    {
        logger.info("---Method Error " + joinPoint.getSignature().getName()+"---");
    }

    @AfterReturning("execution(* com.logesh.spring_boot_rest.service.JobService.getAllJobPosts(..))")
    public void logMethodReturn(JoinPoint joinPoint)
    {
        logger.info("---Method Return " + joinPoint.getSignature().getName()+"---");
    }
    
}
