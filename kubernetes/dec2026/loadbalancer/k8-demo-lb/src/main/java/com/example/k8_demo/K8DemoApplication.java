package com.example.k8_demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class K8DemoApplication {
	private static final Logger LOGGER = LoggerFactory.getLogger(K8DemoApplication.class);

	@GetMapping
	public String getHello() {
		LOGGER.info("Saying Hello");
		return "Hello World from server!";
	}

	@GetMapping("/{username}")
	public String getHelloUser(@PathVariable(value = "username") String userName) {
		LOGGER.info("Saying Hello to {}", userName);
		return "Hello " + userName + "!";
	}

	public static void main(String[] args) {
		SpringApplication.run(K8DemoApplication.class, args);
	}

}
