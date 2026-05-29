package com.logesh.spring_boot_rest.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class ValidationAspect {
    
    private static final Logger logger = LoggerFactory.getLogger(ValidationAspect.class);

    @Around("execution(* com.logesh.spring_boot_rest.service.JobService.getJobPost(..)) && args(postId)")
    public Object validateJobPostId(ProceedingJoinPoint joinPoint, int postId) throws Throwable {
        logger.info("---Validation Aspect - Validating Job Post ID: " + postId + "---");
        
        if (postId <= 0) {
            logger.info("---Validation Aspect - Invalid Job Post ID: " + postId + " ---");
            postId = 1;
        }
        
        return joinPoint.proceed(new Object[]{postId});
    }
}