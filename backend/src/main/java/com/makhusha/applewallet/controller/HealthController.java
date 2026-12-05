package com.makhusha.applewallet.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class HealthController {

    @GetMapping("/api/health")
    public String checkHealth() {
        return "Apple Wallet PoC backend is running!";
    }
}

