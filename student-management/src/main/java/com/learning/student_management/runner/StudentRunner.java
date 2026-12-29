package com.learning.student_management.runner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StudentRunner implements CommandLineRunner {

    @Override
    public void run(String... args) {
        System.out.println("Student Management System started successfully!");
    }
}