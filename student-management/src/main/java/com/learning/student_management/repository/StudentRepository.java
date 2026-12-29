
package com.learning.student_management.repository;

import com.learning.student_management.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    // Derived queries
    List<Student> findByDept_DeptName(String dept);

    List<Student> findByCourse_CourseName(String course);

    List<Student> findByName(String name);

    List<Student> findByEmail(String email);

    List<Student> findByNameContaining(String name);

    List<Student> findByAgeGreaterThan(Integer age);


    // JPQL queries
    @Query("SELECT s FROM Student s WHERE s.age > :age")
    List<Student> findStudentsAboveAge(@Param("age") Integer age);

    @Query("SELECT s FROM Student s WHERE s.dept.deptName = :dept")
    List<Student> findStudentsByDept(@Param("dept") String dept);

    @Query("SELECT s FROM Student s WHERE s.age > :age AND s.dept.deptName = :dept")
    List<Student> findStudentsByAgeAndDept(
            @Param("age") Integer age,
            @Param("dept") String dept);

    @Query("SELECT s FROM Student s WHERE s.dept.deptName = :dept OR s.course.courseName = :course")
    List<Student> findStudentsByDeptOrCourse(
            @Param("dept") String dept,
            @Param("course") String course);

    @Query("SELECT s FROM Student s WHERE s.course.courseName = :course")
    List<Student> findStudentsByCourseJPQL(@Param("course") String course);


    // Native SQL queries
    @Query(value = "SELECT s.* FROM students s JOIN departments d ON s.dept_id = d.id WHERE d.dept_name = :dept", nativeQuery = true)
    List<Student> findStudentsByDeptNative(@Param("dept") String dept);

    @Query(value = "SELECT s.* FROM students s JOIN departments d ON s.dept_id = d.id WHERE s.age > :age AND d.dept_name = :dept", nativeQuery = true)
    List<Student> findStudentsByAgeAndDeptNative(
            @Param("age") Integer age,
            @Param("dept") String dept);

    @Query(value = "SELECT s.* FROM students s JOIN departments d ON s.dept_id = d.id JOIN courses c ON s.course_id = c.id WHERE d.dept_name = :dept OR c.course_name = :course", nativeQuery = true)
    List<Student> findStudentsByDeptOrCourseNative(
            @Param("dept") String dept,
            @Param("course") String course);
}
