package com.example.bookaop.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;

import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class LoggingAspect {
    @Before(
            "execution(* com.example.bookaop.controller.*.*(..))"
    )
    public void logBeforeControllerMethods(
            org.aspectj.lang.JoinPoint joinPoint
    ) {

        String methodName =
                joinPoint.getSignature().getName();

        Object[] args = joinPoint.getArgs();

        log.info(
                "[BEFORE] Method: {} - Args: {}",
                methodName,
                Arrays.toString(args)
        );
    }

    // ==========================================
    // AFTER RETURNING
    // ==========================================

    @AfterReturning(
            pointcut =
                    "execution(* com.example.bookaop.service.*.*(..))",
            returning = "result"
    )
    public void logAfterReturningServiceMethods(
            org.aspectj.lang.JoinPoint joinPoint,
            Object result
    ) {

        String methodName =
                joinPoint.getSignature().getName();

        log.info(
                "[AFTER RETURNING] Method: {} - Result: {}",
                methodName,
                result
        );
    }

    // ==========================================
    // AROUND
    // ==========================================

    @Around(
            "execution(* com.example.bookaop.controller.*.*(..))"
    )
    public Object logExecutionTime(
            ProceedingJoinPoint joinPoint
    ) throws Throwable {

        long startTime = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long endTime = System.currentTimeMillis();

        long executionTime = endTime - startTime;

        log.info(
                "[AROUND] Method: {} executed in {} ms",
                joinPoint.getSignature().getName(),
                executionTime
        );

        return result;
    }
}