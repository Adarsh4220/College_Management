package com.clg.service;

import com.clg.dto.request.StudentRequestDto;
import com.clg.dto.response.CourseResponseDto;
import com.clg.dto.response.StudentResponseDto;

import java.util.List;

public interface StudentService {

    StudentResponseDto createStudent(StudentRequestDto dto);

    List<StudentResponseDto> getAllStudents();

    StudentResponseDto getStudentById(Long id);

    StudentResponseDto updateStudent(Long id, StudentRequestDto dto);

    void deleteStudent(Long id);

    String enrollCourse(Long studentId, Long courseId);

    List<CourseResponseDto> getCoursesByStudent(Long studentId);

    String removeCourse(Long studentId, Long courseId);
}