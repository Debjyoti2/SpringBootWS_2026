package com.spring.SpringBootApp.aop.controller;


import com.spring.SpringBootApp.aop.annotation.HasRoleAccess;
import com.spring.SpringBootApp.aop.service.TestService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class TestController {

    @Autowired
    TestService testService;

    @GetMapping("/test")
    public String testMethod() {
        return testService.testMethod();
    }

    @GetMapping("/test-annotation")
    @HasRoleAccess(role = "admin")
    public String testMethodWithCustomAnnotation() {
        return testService.testMethodWithCustomAnnotation();
    }


}
