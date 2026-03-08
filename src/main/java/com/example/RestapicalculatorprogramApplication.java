package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RestapicalculatorprogramApplication {

	public static void main(String[] args) {

		SpringApplication.run(RestapicalculatorprogramApplication.class, args);
	 IO.println("Spring-boot thread is :"+Thread.currentThread().getName());
	}

}
