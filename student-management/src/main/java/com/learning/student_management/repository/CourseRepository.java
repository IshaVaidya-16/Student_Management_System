package com.learning.student_management.repository;

import com.learning.student_management.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CourseRepository
        extends JpaRepository<Course, Long> {

    Optional<Course> findByCourseName(String courseName);
}