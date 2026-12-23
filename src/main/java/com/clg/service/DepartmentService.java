package com.clg.service;

import com.clg.dto.request.DepartmentRequestDto;
import com.clg.dto.response.DepartmentResponseDto;
import com.clg.dto.response.StudentResponseDto;

import java.util.List;

public interface DepartmentService {

    // Create department
     DepartmentResponseDto createDepartment(DepartmentRequestDto dto);

    // Get all departments
     List<DepartmentResponseDto> getAllDepartments();

     // Get department by ID
     DepartmentResponseDto getDepartmentById(Long id);

    // Update department
     DepartmentResponseDto updateDepartment(Long id,
                                          DepartmentRequestDto dto);
     // Delete department
    void deleteDepartment(Long id);

    // Get all students by department
     List<StudentResponseDto> getStudentsByDepartment(Long id);
}