package com.spring.SpringBootApp.aop.service;

import com.spring.SpringBootApp.aop.annotation.HasRoleAccess;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class TestService {

    public String  testMethod() {
        log.info("testMethod called");
        return "testMethod called";
    }


    public String  testMethodWithCustomAnnotation() {
        log.info("testMethodWithCustomAnnotation called");
        return "testMethodWithCustomAnnotation called";
    }
}
