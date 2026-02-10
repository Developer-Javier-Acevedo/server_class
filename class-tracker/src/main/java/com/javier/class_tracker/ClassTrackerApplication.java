package com.javier.class_tracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.javier.class_tracker.security.JwtProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
@EnableConfigurationProperties(JwtProperties.class)
@SpringBootApplication
public class ClassTrackerApplication {

	public static void main(String[] args) {
		SpringApplication.run(ClassTrackerApplication.class, args);
	}

}
