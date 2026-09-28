package com.spring.SpringBootApp.aop;

import com.spring.SpringBootApp.aop.annotation.HasRoleAccess;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@Aspect
public class LoggingAspect {


    @Before("PointCuts.serviceMethod()")
    public void logBefore(JoinPoint joinPoint) {
       log.info("Method {} is called with arguments {}", joinPoint.getSignature().getName(), joinPoint.getArgs());
       log.info("AOP Works !!!");
    }


    @Before("PointCuts.customAnnotation(hasRoleAccess)")
    public void logBeforeWithCustomAnnotation(JoinPoint joinPoint, HasRoleAccess hasRoleAccess) {
       log.info("Method {} is called with arguments {} Role {}", joinPoint.getSignature().getName(), joinPoint.getArgs(), hasRoleAccess.role());
       log.info("AOP Works With CustomAnnotation!!!");
    }



}
