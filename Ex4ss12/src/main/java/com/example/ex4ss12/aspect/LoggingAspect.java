package com.example.ex4ss12.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    // BEFORE
    @Before(
            "execution(* com.example.ex4ss12.controller.*.*(..))"
    )
    public void logBeforeController(
            JoinPoint joinPoint
    ) {

        System.out.println(
                "========== BEFORE =========="
        );

        System.out.println(
                "Method: "
                        + joinPoint.getSignature().getName()
        );

        System.out.println(
                "Arguments: "
                        + Arrays.toString(
                        joinPoint.getArgs()
                )
        );
    }

    // AFTER THROWING
    @AfterThrowing(
            pointcut =
                    "execution(* com.example.ex4ss12.service.*.*(..))",
            throwing = "ex"
    )
    public void logAfterThrowing(
            JoinPoint joinPoint,
            Exception ex
    ) {

        System.out.println(
                "======= AFTER THROWING ======="
        );

        System.out.println(
                "Method: "
                        + joinPoint.getSignature().getName()
        );

        System.out.println(
                "Exception message: "
                        + ex.getMessage()
        );
    }

    // AROUND
    @Around(
            "execution(* com.example.ex4ss12.controller.*.*(..))"
    )
    public Object measureExecutionTime(
            ProceedingJoinPoint joinPoint
    ) throws Throwable {

        long start =
                System.currentTimeMillis();

        Object result =
                joinPoint.proceed();

        long end =
                System.currentTimeMillis();

        System.out.println(
                "========== AROUND =========="
        );

        System.out.println(
                joinPoint.getSignature().getName()
                        + " executed in "
                        + (end - start)
                        + " ms"
        );

        return result;
    }
}
