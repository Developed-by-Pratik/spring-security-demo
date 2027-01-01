package com.security.demo;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Slf4j
@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
		var applicationContext = SpringApplication.run(DemoApplication.class, args);
		log.info("{} started successfully", applicationContext.getEnvironment().getProperty("spring.application.name"));
	}

}
