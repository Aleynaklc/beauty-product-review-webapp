package com.example.usermanagement;

import org.springframework.boot.SpringApplication;

public class TestWebProgrammingProjectApplication {

	public static void main(String[] args) {
		SpringApplication.from(WebProgrammingProjectApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
