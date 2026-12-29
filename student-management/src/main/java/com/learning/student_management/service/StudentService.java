
package com.learning.student_management.service;

import com.learning.student_management.dto.StudentDTO;
import com.learning.student_management.entity.Student;
import com.learning.student_management.entity.Department;
import com.learning.student_management.entity.Course;

import com.learning.student_management.repository.StudentRepository;
import com.learning.student_management.repository.DepartmentRepository;
import com.learning.student_management.repository.CourseRepository;

import com.learning.student_management.exception.ResourceNotFoundException;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final DepartmentRepository departmentRepository;
    private final CourseRepository courseRepository;

    // Constructor Injection
    public StudentService(
            StudentRepository studentRepository,
            DepartmentRepository departmentRepository,
            CourseRepository courseRepository) {

        this.studentRepository = studentRepository;
        this.departmentRepository = departmentRepository;
        this.courseRepository = courseRepository;
    }

    // CREATE / UPDATE
    public Student save(Student student) {

        System.out.println("Inside StudentService save method");

        Student saved = studentRepository.save(student);

        System.out.println("Saved student ID: " + saved.getId());

        return saved;
    }

    // READ BY ID
    public Student findById(Long id) {

        return studentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Student not found with ID: " + id
                        )
                );
    }

    // READ ALL
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    // FIND BY DEPARTMENT
    public List<Student> findByDept(String dept) {
        return studentRepository.findByDept_DeptName(dept);
    }

    // FIND BY NAME
    public List<Student> findByName(String name) {
        return studentRepository.findByName(name);
    }

    // FIND BY COURSE
    public List<Student> findByCourse(String course) {
        return studentRepository.findByCourse_CourseName(course);
    }

    // FIND BY EMAIL
    public List<Student> findByEmail(String email) {
        return studentRepository.findByEmail(email);
    }

    // PARTIAL NAME SEARCH
    public List<Student> findByNameContaining(String name) {
        return studentRepository.findByNameContaining(name);
    }

    // FIND STUDENTS ABOVE AGE
    public List<Student> findByAgeGreaterThan(Integer age) {
        return studentRepository.findByAgeGreaterThan(age);
    }

    // DELETE BY ID
    public void deleteById(Long id) {
        studentRepository.deleteById(id);
    }

    // ENTITY TO DTO
    public StudentDTO convertToDTO(Student student) {

        StudentDTO dto = new StudentDTO();

        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        dto.setAge(student.getAge());

        dto.setCourse(student.getCourse().getCourseName());
        dto.setDept(student.getDept().getDeptName());

        return dto;
    }

    // DTO TO ENTITY
    public Student convertToEntity(StudentDTO dto) {

        Student student = new Student();

        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setAge(dto.getAge());

        Course course = courseRepository.findByCourseName(dto.getCourse())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Course not found: " + dto.getCourse()
                        )
                );

        Department dept = departmentRepository.findByDeptName(dto.getDept())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Department not found: " + dto.getDept()
                        )
                );

        student.setCourse(course);
        student.setDept(dept);

        return student;
    }

    // GET ALL STUDENTS AS DTO
    public List<StudentDTO> findAllDTO() {

        List<Student> students = studentRepository.findAll();

        return students.stream()
                .map(this::convertToDTO)
                .toList();
    }

    // PAGINATION AND SORTING
    public Page<StudentDTO> findAllPaginated(
            int page,
            int size,
            String sortBy,
            String direction) {

        if (page < 0) {
            throw new IllegalArgumentException(
                    "Page number cannot be negative"
            );
        }

        if (size <= 0) {
            throw new IllegalArgumentException(
                    "Page size must be greater than zero"
            );
        }

        if (!direction.equalsIgnoreCase("ASC") &&
                !direction.equalsIgnoreCase("DESC")) {

            throw new IllegalArgumentException(
                    "Sort direction must be ASC or DESC"
            );
        }

        if (!List.of(
                "id", "name", "email", "age", "course", "dept"
        ).contains(sortBy)) {

            throw new IllegalArgumentException(
                    "Invalid sort field: " + sortBy
            );
        }

        // Map DTO sort fields to entity properties
        String entitySortField = switch (sortBy) {
            case "course" -> "course.courseName";
            case "dept" -> "dept.deptName";
            default -> sortBy;
        };

        Sort.Direction sortDirection =
                Sort.Direction.fromString(direction);

        Sort sort = Sort.by(sortDirection, entitySortField);

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Student> students =
                studentRepository.findAll(pageable);

        return students.map(this::convertToDTO);
    }

    // JPQL: STUDENTS ABOVE AGE
    public List<Student> findStudentsAboveAge(Integer age) {
        return studentRepository.findStudentsAboveAge(age);
    }

    // JPQL: DEPARTMENT FILTER
    public List<Student> findStudentsByDept(String dept) {
        return studentRepository.findStudentsByDept(dept);
    }

    // JPQL: AGE AND DEPARTMENT
    public List<Student> findStudentsByAgeAndDept(
            Integer age, String dept) {

        return studentRepository.findStudentsByAgeAndDept(age, dept);
    }

    // JPQL: DEPARTMENT OR COURSE
    public List<Student> findStudentsByDeptOrCourse(
            String dept, String course) {

        return studentRepository.findStudentsByDeptOrCourse(
                dept, course
        );
    }

    // JPQL: COURSE FILTER
    public List<Student> findStudentsByCourseJPQL(String course) {
        return studentRepository.findStudentsByCourseJPQL(course);
    }

    // NATIVE SQL: DEPARTMENT FILTER
    public List<Student> findStudentsByDeptNative(String dept) {
        return studentRepository.findStudentsByDeptNative(dept);
    }

    // NATIVE SQL: AGE AND DEPARTMENT
    public List<Student> findStudentsByAgeAndDeptNative(
            Integer age, String dept) {

        return studentRepository.findStudentsByAgeAndDeptNative(
                age, dept
        );
    }

    // NATIVE SQL: DEPARTMENT OR COURSE
    public List<Student> findStudentsByDeptOrCourseNative(
            String dept, String course) {

        return studentRepository.findStudentsByDeptOrCourseNative(
                dept, course
        );
    }
}
