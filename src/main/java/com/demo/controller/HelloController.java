package com.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class HelloController {

    @GetMapping("/hello")
    public Map<String, String> hello() {
        return Map.of(
            "message", "Hello from Jenkins Demo App!",
            "status", "running"
        );
    }

    @GetMapping("/hello/{name}")
    public Map<String, String> helloName(@PathVariable String name) {
        return Map.of(
            "message", "Hello, " + name + "! CI/CD is working!",
            "status", "running"
        );
    }

    @GetMapping("/version")
    public Map<String, String> version() {
        return Map.of(
            "app", "jenkins-demo",
            "version", "1.0.0",
            "java", System.getProperty("java.version")
        );
    }

}
