package com.TestTeam.testingAutomation.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String hello() {
        return "Hello, world!', 'Hello from feature branch!";
    }
    @GetMapping("/time")
    public String time() {
        return "Server time: " + Instant.now().toString();
    }
}
