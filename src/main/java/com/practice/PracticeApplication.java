package com.practice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PracticeApplication {

	public static void main(String[] args) {
		int x =100;
		int y =200;
		SpringApplication.run(PracticeApplication.class, args);
   System.out.println("testing the api");
	}

}
