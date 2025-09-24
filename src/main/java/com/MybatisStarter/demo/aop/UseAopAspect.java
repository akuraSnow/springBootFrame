package com.MybatisStarter.demo.aop;


import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class UseAopAspect {

    @Pointcut("@annotation(com.MybatisStarter.demo.annotation.UseAop)" )
    public void useAopPointcut() {

    }

    @Before("useAopPointcut()")
    public void before() {
        System.out.println("AOP before method execution");
    }

    @After("useAopPointcut()")
    public void after() {
        System.out.println("AOP after method execution");
    }

    @AfterReturning("useAopPointcut()")
    public void afterReturning() {
        System.out.println("AOP after returning");
    }

    @AfterThrowing("useAopPointcut()")
    public void afterThrowing() {
        System.out.println("AOP after throwing exception");
    }

    @Around("useAopPointcut()")
    public Object around(ProceedingJoinPoint pjp) {

        System.out.println("AOP around before method execution");

        try {
            // Proceed with the original method execution
            return pjp.proceed();
        } catch (Throwable throwable) {
            throwable.printStackTrace();
        }

        System.out.println("AOP around method execution");
        return null;
    }
}
