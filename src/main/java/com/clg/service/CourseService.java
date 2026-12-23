package com.clg.service;

import com.clg.dto.request.CourseRequestDto;
import com.clg.dto.response.CourseResponseDto;
import com.clg.dto.response.StudentResponseDto;

import java.util.List;


public interface CourseService {


    // Create course
     CourseResponseDto createCourse(CourseRequestDto dto);

    // Get all courses
     List<CourseResponseDto> getAllCourses() ;

    // Get course by ID
    CourseResponseDto getCourseById(Long id) ;

    // Update course
    CourseResponseDto updateCourse(Long id, CourseRequestDto dto);

    // Delete course
     void deleteCourse(Long id);

    // Get students enrolled in a course
      List<StudentResponseDto> getStudentsByCourse(Long courseId);




}
