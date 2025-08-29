package com.angelmohan.microdemo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class GreetingController {

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of("status", "UP"));
    }

    @GetMapping("/greet/{name}")
    public ResponseEntity<Map<String, String>> greet(@PathVariable("name") String name) {
        return ResponseEntity.ok(Map.of("message", "Hello, " + name + "!"));
    }
}
