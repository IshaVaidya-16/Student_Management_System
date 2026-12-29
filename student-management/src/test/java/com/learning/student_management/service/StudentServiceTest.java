
package com.learning.student_management.service;

import com.learning.student_management.entity.Student;
import com.learning.student_management.entity.Course;
import com.learning.student_management.entity.Department;
import com.learning.student_management.repository.StudentRepository;
import com.learning.student_management.repository.DepartmentRepository;
import com.learning.student_management.repository.CourseRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private DepartmentRepository departmentRepository;

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    void testFindByDept() {

        Student student = new Student();

        Department department = new Department();
        department.setId(1L);
        department.setDeptName("Computer Science");

        Course course = new Course();
        course.setId(1L);
        course.setCourseName("Java");

        student.setId(1L);
        student.setName("Amit");
        student.setEmail("amit@gmail.com");
        student.setAge(23);
        student.setCourse(course);
        student.setDept(department);

        when(studentRepository.findByDept_DeptName("Computer Science"))
                .thenReturn(List.of(student));

        List<Student> result =
                studentService.findByDept("Computer Science");

        assertEquals(1, result.size());
        assertEquals("Amit", result.get(0).getName());

        verify(studentRepository)
                .findByDept_DeptName("Computer Science");
    }

    @Test
    void testFindByDeptWhenNoStudentsFound() {

        when(studentRepository.findByDept_DeptName("Mechanical"))
                .thenReturn(List.of());

        List<Student> result =
                studentService.findByDept("Mechanical");

        assertEquals(0, result.size());

        verify(studentRepository)
                .findByDept_DeptName("Mechanical");
    }
}
