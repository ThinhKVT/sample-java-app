package com.jenkins.demo.controller;

import com.jenkins.demo.model.HelloResponse;
import com.jenkins.demo.service.IHelloService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final IHelloService helloService;

    public HelloController(IHelloService helloService) {
        this.helloService = helloService;
    }

    @GetMapping("/")
    public HelloResponse hello() {
        return helloService.getHello();
    }
}
