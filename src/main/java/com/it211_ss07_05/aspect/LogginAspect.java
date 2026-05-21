package com.it211_ss07_05.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LogginAspect {
    @Before("execution(* com.it211_ss07_05..*.*(..))")
    public void logBefore(JoinPoint joinPoint){
        System.out.println("Start method: "+ joinPoint.getSignature().getName());
    }

    @AfterReturning("execution(* com.it211_ss07_05..*.*(..))")
    public void logAfter(JoinPoint joinPoint){
        System.out.println("Completed method: "+joinPoint.getSignature().getName());
    }
    @AfterThrowing(pointcut = "execution(* com.it211_ss07_05..*.*(..))",
                    throwing = "ex")
    public void LogError(JoinPoint joinPoint, Exception ex){
        System.out.println("Error: "+joinPoint.getSignature().getName()+ " |message: "+ex.getMessage());
    }

}
