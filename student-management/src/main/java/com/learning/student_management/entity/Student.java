package com.learning.student_management.entity;

import jakarta.persistence.*;

@Entity // Tells Hibernate that this Java class represents a database entity
@Table(name="students") //Specifies the database table name.
public class Student {

    @Id //Specifies the primary key of the table.

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //Tells Hibernate that the database should generate the ID automatically
    // using its identity/auto-increment mechanism

    private Long id;
    private String name,email;
    private Integer age;

    @ManyToOne
    @JoinColumn(name = "dept_id")
    private Department dept;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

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

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public Department getDept() {
        return dept;
    }

    public void setDept(Department dept) {
        this.dept = dept;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}
