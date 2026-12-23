package com.clg.repository;

import com.clg.entity.StudentDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<StudentDetails, Long> {
    List<StudentDetails> findByDepartmentId(Long departmentId);
    boolean existsByUsn(String usn);

    boolean existsByEmail(String email);
    // Get all students with department
    @Query("""
        SELECT s FROM StudentDetails s
        JOIN FETCH s.department
        """)
    List<StudentDetails> findAllWithDepartment();

    // Get student by ID with department
    @Query("""
        SELECT s FROM StudentDetails s
        JOIN FETCH s.department
        WHERE s.id = :id
        """)
    Optional<StudentDetails> findByIdWithDepartment(
            @Param("id") Long id);

    // Get students by department
    @Query("""
        SELECT s FROM StudentDetails s
        JOIN FETCH s.department d
        WHERE d.id = :departmentId
        """)
    List<StudentDetails> findStudentsByDepartment(
            @Param("departmentId") Long departmentId);

    // Get students enrolled in a course
    @Query("""
        SELECT s FROM StudentDetails s
        JOIN FETCH s.department
        JOIN s.courses c
        WHERE c.id = :courseId
        """)
    List<StudentDetails> findStudentsByCourse(
            @Param("courseId") Long courseId);

    // Get students assigned to a mentor
    @Query("""
        SELECT s FROM StudentDetails s
        JOIN FETCH s.department
        WHERE s.mentor.id = :mentorId
        """)
    List<StudentDetails> findStudentsByMentor(
            @Param("mentorId") Long mentorId);

    // Get student along with mentor, teacher and department
    @Query("""
        SELECT s FROM StudentDetails s
        LEFT JOIN FETCH s.mentor m
        LEFT JOIN FETCH m.teacher t
        LEFT JOIN FETCH t.department
        WHERE s.id = :studentId
        """)
    Optional<StudentDetails> findStudentWithMentor(
            @Param("studentId") Long studentId);
}
