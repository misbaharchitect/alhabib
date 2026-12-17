package com.example.docker_demo.api;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloApi {
    private static final Logger LOGGER = LoggerFactory.getLogger(HelloApi.class);

    @GetMapping
    public String getHello() {
        LOGGER.info("Server is saying Hello");
        return "Hello World!";
    }

    @GetMapping("/{userId}")
    public String getHello(@PathVariable String userId) {
        LOGGER.info("Server is saying Hello to user {}", userId);
        return "Hello " + userId + " !";
    }
}
