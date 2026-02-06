package com.jenkins.demo.service;

import com.jenkins.demo.model.HelloResponse;
import org.springframework.stereotype.Service;

@Service
public class HelloService implements IHelloService {

    private static final String VERSION = "1.0.0";

    @Override
    public HelloResponse getHello() {
        return new HelloResponse("Hello from Jenkins Java CI/CD Demo!", VERSION);
    }
}
