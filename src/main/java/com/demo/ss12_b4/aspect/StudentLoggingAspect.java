package com.demo.ss12_b4.aspect;

import com.demo.ss12_b4.exception.StudentNotFoundException;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class StudentLoggingAspect {
    private static final Logger logger = LoggerFactory.getLogger(StudentLoggingAspect.class);

    @Before("execution(* com.demo.ss12_b4.controller.*.*(..))")
    public void logBeforeController(JoinPoint joinPoint) {
        logger.info("Request den controller: {} voi args: {}",
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs()));
    }

    @AfterThrowing(pointcut = "execution(* com.demo.ss12_b4.service.*.*(..))", throwing = "ex")
    public void logServiceException(JoinPoint joinPoint, StudentNotFoundException ex) {
        logger.warn("StudentNotFoundException bi nem o method {}: {}",
                joinPoint.getSignature().getName(),
                ex.getMessage());
    }

    @Around("execution(* com.demo.ss12_b4.controller.*.*(..))")
    public Object logControllerTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        try {
            return joinPoint.proceed();
        } finally {
            long end = System.currentTimeMillis();
            logger.info("Method controller {} chay trong {} ms",
                    joinPoint.getSignature().getName(),
                    end - start);
        }
    }
}
