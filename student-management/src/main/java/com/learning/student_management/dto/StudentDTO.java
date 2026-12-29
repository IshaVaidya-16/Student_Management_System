package com.learning.student_management.dto;

import jakarta.validation.constraints.*;

public class StudentDTO {
    private Long id;
    @NotBlank(message ="Student name cannot be empty!")
    private String name;
    @Email(message="please enter email in valid format")
    private String email;
    String course,dept;
    @NotNull(message="age cannot be null")
    @Min(value=18,message="Student should be atleast 18")
    @Max(value=100,message="Max age of student can be 100")
    private Integer age;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}
