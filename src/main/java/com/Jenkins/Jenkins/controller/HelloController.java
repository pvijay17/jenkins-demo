package com.Jenkins.Jenkins.controller;


import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Jenkins CI/CD!";
    }

    @PostMapping("/users")
    public String createUser(@RequestBody String user) {
        return "User created: " + user;
    }
}