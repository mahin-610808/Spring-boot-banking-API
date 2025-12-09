package com.mahin.bank.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* com.mahin.bank.service.*.*(..))")
    public void beforeAdvice(){
        System.out.println("Method is starting,,");
    }
    @After("execution(* com.mahin.bank.service.*.*(..))")
    public void afterAdvice(){
        System.out.println("Method is finish,,");
    }

    @AfterReturning("execution(* com.mahin.bank.service.*.*(..))")
    public void afterReturningAdvice() {
        System.out.println("AOP AFTER RETURNING → Successful execution.");
    }

    @AfterThrowing("execution(* com.mahin.bank.service.*.*(..))")
    public void afterThrowingAdvice() {
        System.out.println("AOP AFTER THROWING → Exception occurred!");
    }


    @Around("execution(* com.mahin.bank.service.*.*(..))")
    public Object aroundAdvice(ProceedingJoinPoint point) throws Throwable{
        System.out.println("Before methode");
        Object result=point.proceed(); // important line withdraw, deposit, transfer call hoi ei line
        System.out.println("after methode");
        return result;
    }


}
