
package com.learning.student_management.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.learning.student_management.entity.Student;
import com.learning.student_management.service.StudentService;
import com.learning.student_management.dto.StudentDTO;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
        System.out.println("StudentController initialized");
    }

    // GET STUDENT BY ID
    @GetMapping("/{id}")
    public ResponseEntity<StudentDTO> getStudentById(
            @PathVariable Long id) {

        Student student = studentService.findById(id);

        StudentDTO responseDTO =
                studentService.convertToDTO(student);

        return ResponseEntity.ok(responseDTO);
    }

    // GET ALL STUDENTS
    @GetMapping
    public List<StudentDTO> getAllStudents() {
        return studentService.findAllDTO();
    }

    // FILTER BY DEPARTMENT
    @GetMapping("/filter")
    public List<StudentDTO> filterStudents(
            @RequestParam String dept) {

        return studentService.findByDept(dept)
                .stream()
                .map(studentService::convertToDTO)
                .toList();
    }

    // FILTER BY NAME
    @GetMapping("/filterName")
    public List<StudentDTO> filterByName(
            @RequestParam String name) {

        return studentService.findByName(name)
                .stream()
                .map(studentService::convertToDTO)
                .toList();
    }

    // FILTER BY COURSE
    @GetMapping("/filterCourse")
    public List<StudentDTO> filterByCourse(
            @RequestParam String course) {

        return studentService.findByCourse(course)
                .stream()
                .map(studentService::convertToDTO)
                .toList();
    }

    // FILTER BY EMAIL
    @GetMapping("/filterEmail")
    public List<StudentDTO> filterByEmail(
            @RequestParam String email) {

        return studentService.findByEmail(email)
                .stream()
                .map(studentService::convertToDTO)
                .toList();
    }

    // SEARCH BY PARTIAL NAME
    @GetMapping("/searchName")
    public List<StudentDTO> searchByName(
            @RequestParam String name) {

        return studentService.findByNameContaining(name)
                .stream()
                .map(studentService::convertToDTO)
                .toList();
    }

    // FILTER BY AGE
    @GetMapping("/ageGreaterThan")
    public List<StudentDTO> ageGreaterThan(
            @RequestParam Integer age) {

        return studentService.findByAgeGreaterThan(age)
                .stream()
                .map(studentService::convertToDTO)
                .toList();
    }

    // ADD STUDENT
    @PostMapping
    public ResponseEntity<StudentDTO> addStudent(
            @Valid @RequestBody StudentDTO studentDTO) {

        Student student =
                studentService.convertToEntity(studentDTO);

        Student savedStudent = studentService.save(student);

        StudentDTO responseDTO =
                studentService.convertToDTO(savedStudent);

        return ResponseEntity.status(201).body(responseDTO);
    }

    // UPDATE STUDENT
    @PutMapping("/{id}")
    public ResponseEntity<StudentDTO> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentDTO studentDTO) {

        Student student = studentService.findById(id);

        student.setName(studentDTO.getName());
        student.setEmail(studentDTO.getEmail());
        student.setAge(studentDTO.getAge());

        // Retrieve Course and Department entities
        Student updatedDetails =
                studentService.convertToEntity(studentDTO);

        student.setCourse(updatedDetails.getCourse());
        student.setDept(updatedDetails.getDept());

        Student updatedStudent =
                studentService.save(student);

        StudentDTO responseDTO =
                studentService.convertToDTO(updatedStudent);

        return ResponseEntity.ok(responseDTO);
    }

    // PAGINATION AND SORTING
    @GetMapping("/paginated")
    public Page<StudentDTO> getStudentsPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "ASC") String direction) {

        return studentService.findAllPaginated(
                page, size, sortBy, direction);
    }

    // DELETE STUDENT
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(
            @PathVariable Long id) {

        Student student = studentService.findById(id);

        studentService.deleteById(student.getId());

        return ResponseEntity.noContent().build();
    }

    // JPQL: STUDENTS ABOVE AGE
    @GetMapping("/aboveAge")
    public List<StudentDTO> findStudentsAboveAge(
            @RequestParam Integer age) {

        return studentService.findStudentsAboveAge(age)
                .stream()
                .map(studentService::convertToDTO)
                .toList();
    }

    // JPQL: DEPARTMENT
    @GetMapping("/DeptFind")
    public List<StudentDTO> findStudentsByDept(
            @RequestParam String dept) {

        return studentService.findStudentsByDept(dept)
                .stream()
                .map(studentService::convertToDTO)
                .toList();
    }

    // JPQL: AGE AND DEPARTMENT
    @GetMapping("/filterAgeAndDept")
    public List<StudentDTO> filterAgeAndDept(
            @RequestParam Integer age,
            @RequestParam String dept) {

        return studentService.findStudentsByAgeAndDept(
                        age, dept)
                .stream()
                .map(studentService::convertToDTO)
                .toList();
    }

    // JPQL: DEPARTMENT OR COURSE
    @GetMapping("/filterDeptOrCourse")
    public List<StudentDTO> filterDeptOrCourse(
            @RequestParam String dept,
            @RequestParam String course) {

        return studentService.findStudentsByDeptOrCourse(
                        dept, course)
                .stream()
                .map(studentService::convertToDTO)
                .toList();
    }

    // JPQL: COURSE
    @GetMapping("/courseJPQL")
    public List<StudentDTO> findStudentsByCourseJPQL(
            @RequestParam String course) {

        return studentService.findStudentsByCourseJPQL(course)
                .stream()
                .map(studentService::convertToDTO)
                .toList();
    }

    // NATIVE SQL: DEPARTMENT
    @GetMapping("/deptNative")
    public ResponseEntity<List<StudentDTO>> findStudentsByDeptNative(
            @RequestParam String dept) {

        List<StudentDTO> students =
                studentService.findStudentsByDeptNative(dept)
                        .stream()
                        .map(studentService::convertToDTO)
                        .toList();

        return ResponseEntity.ok(students);
    }

    // NATIVE SQL: AGE AND DEPARTMENT
    @GetMapping("/filterAgeAndDeptNative")
    public ResponseEntity<List<StudentDTO>> findStudentsByAgeAndDeptNative(
            @RequestParam Integer age,
            @RequestParam String dept) {

        List<StudentDTO> students =
                studentService.findStudentsByAgeAndDeptNative(
                                age, dept)
                        .stream()
                        .map(studentService::convertToDTO)
                        .toList();

        return ResponseEntity.ok(students);
    }

    // NATIVE SQL: DEPARTMENT OR COURSE
    @GetMapping("/filterDeptOrCourseNative")
    public ResponseEntity<List<StudentDTO>> findStudentsByDeptOrCourseNative(
            @RequestParam String dept,
            @RequestParam String course) {

        List<StudentDTO> students =
                studentService.findStudentsByDeptOrCourseNative(
                                dept, course)
                        .stream()
                        .map(studentService::convertToDTO)
                        .toList();

        return ResponseEntity.ok(students);
    }
}
