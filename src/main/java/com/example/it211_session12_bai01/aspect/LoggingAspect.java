package com.example.it211_session12_bai01.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* com.example.it211_session12_bai01.controller.*.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        System.out.println("[@Before] Method: " + joinPoint.getSignature().getName()
                + " | Args: " + Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning(value = "execution(* com.example.it211_session12_bai01.service.*.*(..))", returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        System.out.println("[@AfterReturning] Method: " + joinPoint.getSignature().getName()
                + " | Result: " + result);
    }

    @Around("execution(* com.example.it211_session12_bai01.controller.*.*(..))")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long duration = System.currentTimeMillis() - start;
        System.out.println("[@Around] Method: " + joinPoint.getSignature().getName()
                + " | Execution time: " + duration + "ms");
        return result;
    }
}
