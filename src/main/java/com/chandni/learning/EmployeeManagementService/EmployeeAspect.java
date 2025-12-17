package com.chandni.learning.EmployeeManagementService;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;


@Component
@Aspect
public class EmployeeAspect {


    @Before(value = "execution(* com.chandni.learning.EmployeeManagementService.controller..*(..))")
    public void beforeAdvice(JoinPoint joinpoint) {
        System.out.println("BeforeEmployeeAspect>>>>>");
    }

    @After(value = "execution(* com.chandni.learning.EmployeeManagementService.controller..*(..))")
    public void afterAdvice(JoinPoint joinpoint) {
        System.out.println("AfterEmployeeAspect>>>>>");
    }

    @AfterReturning(value = "execution(* com.chandni.learning.EmployeeManagementService.controller..*(..))")
    public void afterReturnAdvice(JoinPoint joinpoint) {
        System.out.println("AfterReturnEmployeeAspect>>>>>");
    }

    @Around(value = "execution(* com.chandni.learning.EmployeeManagementService.controller..*(..))")
    public void aroundAdvice(ProceedingJoinPoint joinpoint) {
        System.out.println("AroundEmployeeAspect>>>>>");
        try {
            joinpoint.proceed();
        }catch(Throwable t){
            System.out.println("exception occure while procees() "+t.getMessage());
        }
    }

}






