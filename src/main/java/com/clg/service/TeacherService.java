package com.clg.service;

import com.clg.dto.request.TeacherRequestDto;
import com.clg.dto.response.TeacherResponseDto;

import java.util.List;

public interface TeacherService {

    // Create teacher
     TeacherResponseDto createTeacher(TeacherRequestDto dto);

    // Get all teachers
     List<TeacherResponseDto> getAllTeachers();

    // Get teacher by ID
     TeacherResponseDto getTeacherById(Long id);

    // Update teacher
    TeacherResponseDto updateTeacher(Long id, TeacherRequestDto dto);

    // Delete teacher
     void deleteTeacher(Long id);

    // Get teachers by department
      List<TeacherResponseDto> getTeachersByDepartment(
            Long departmentId);

    // JOIN FETCH
      List<TeacherResponseDto> getAllTeachersOptimized();



}