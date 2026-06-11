package com.arpitha.UserTaskManagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class UserTaskManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(UserTaskManagementApplication.class, args);
	}

}
