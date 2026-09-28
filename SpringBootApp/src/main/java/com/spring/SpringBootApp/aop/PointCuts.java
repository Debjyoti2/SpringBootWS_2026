package com.spring.SpringBootApp.aop;

import com.spring.SpringBootApp.aop.annotation.HasRoleAccess;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PointCuts {

    @Pointcut("execution(* com.spring.SpringBootApp.aop.service.*.*(..))")
    public void serviceMethod(){
    }


    @Pointcut("@annotation(hasRoleAccess)")
    public void customAnnotation(HasRoleAccess hasRoleAccess){
    }


}
