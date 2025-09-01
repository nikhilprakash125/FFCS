package com.example.enrollmentservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate; // <-- Add this import

@SpringBootApplication
public class EnrollmentserviceApplication {

	@Bean // <-- Add this annotation
	public RestTemplate getRestTemplate() {
		return new RestTemplate();
	}

	public static void main(String[] args) {
		SpringApplication.run(EnrollmentserviceApplication.class, args);
	}

}