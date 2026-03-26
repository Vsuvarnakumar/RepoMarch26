package com.example.Resume.Checker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ResumeCheckerApplication {

	public static void main(String[] args) {
		SpringApplication.run(ResumeCheckerApplication.class, args);
	}

}
