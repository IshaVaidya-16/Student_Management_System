package com.learning.student_management;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController //Marks the class as a REST controller
public class HelloController {

    @GetMapping("/hello") //Handles HTTP GET requests.
    public String sayHello()
    {
        return "Hello Isha!! You are the best.";
    }
}
//hello-> API endpoint