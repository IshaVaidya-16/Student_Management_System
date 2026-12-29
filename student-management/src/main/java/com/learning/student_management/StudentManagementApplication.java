package com.learning.student_management;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// A combination of three annotations:@Configuration,@EnableAutoConfiguration,@ComponentScan
@SpringBootApplication

public class StudentManagementApplication {

	public static void main(String[] args) {

		//starts the spring application and initializes spring ioc container
		SpringApplication.run(StudentManagementApplication.class, args);
	}

}
