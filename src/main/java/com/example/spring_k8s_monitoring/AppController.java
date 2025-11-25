package com.example.spring_k8s_monitoring;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppController {
    @GetMapping("/info")
    public String getData() {
        return "App is up!!";
    }

    @GetMapping("/getError")
    public void getError() {
        throw new RuntimeException("Error");
    }
}