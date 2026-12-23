package com.clg.repository;



import com.clg.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository
        extends JpaRepository<Course, Long> {
    boolean existsByCourseCode(String courseCode);

    // Get all courses with department
    @Query("""
        SELECT c FROM Course c
        JOIN FETCH c.department
        """)
    List<Course> findAllWithDepartment();

    // Get course by ID with department
    @Query("""
        SELECT c FROM Course c
        JOIN FETCH c.department
        WHERE c.id = :id
        """)
    Optional<Course> findByIdWithDepartment(
            @Param("id") Long id);

    // Get courses enrolled by a student
    @Query("""
        SELECT c FROM Course c
        JOIN FETCH c.department
        JOIN c.students s
        WHERE s.id = :studentId
        """)
    List<Course> findCoursesByStudent(
            @Param("studentId") Long studentId);

}
