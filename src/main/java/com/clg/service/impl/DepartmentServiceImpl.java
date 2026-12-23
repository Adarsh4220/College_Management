package com.clg.service.impl;

import com.clg.dto.request.DepartmentRequestDto;
import com.clg.dto.response.DepartmentResponseDto;
import com.clg.dto.response.StudentResponseDto;
import com.clg.entity.Department;
import com.clg.mapper.DepartmentMapper;
import com.clg.mapper.StudentMapper;
import com.clg.repository.DepartmentRepository;

import com.clg.exception.ResourceNotFoundException;
import com.clg.exception.ResourceAlreadyExistsException;
import com.clg.exception.ResourceConflictException;
import com.clg.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
@Transactional
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    private final DepartmentMapper departmentMapper;

    private final StudentMapper studentMapper;


    // Create department
    @Override
    public DepartmentResponseDto createDepartment(DepartmentRequestDto dto) {



        if (departmentRepository.existsByDepartmentCode(
                dto.getDepartmentCode())) {

            throw new ResourceAlreadyExistsException(
                    "Department code already exists");
        }

        Department department = departmentMapper.toEntity(dto);

        return departmentMapper.toDto(
                departmentRepository.save(department));
    }


    // Get all departments
    @Override
    public List<DepartmentResponseDto> getAllDepartments() {

        return departmentRepository.findAll()
                .stream()
                .map(departmentMapper::toDto)
                .toList();
    }


    // Get department by ID
    @Override
    public DepartmentResponseDto getDepartmentById(Long id) {

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with ID: " + id));

        return departmentMapper.toDto(department);
    }


    // Update department
    @Override
    public DepartmentResponseDto updateDepartment(Long id,
                                          DepartmentRequestDto dto) {

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with ID: " + id));


        if (!Objects.equals(department.getDepartmentCode(),
                dto.getDepartmentCode()) &&
                departmentRepository.existsByDepartmentCode(
                        dto.getDepartmentCode())) {

            throw new ResourceAlreadyExistsException(
                    "Department code already exists");
        }

        department.setDepartmentName(dto.getDepartmentName());

        department.setDepartmentCode(dto.getDepartmentCode());

        return departmentMapper.toDto(
                departmentRepository.save(department));
    }


    // Delete department
    @Override
    public void deleteDepartment(Long id) {

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with ID: " + id));

        if (!department.getStudents().isEmpty()) {

            throw new ResourceConflictException(
                    "Cannot delete department containing students");
        }

        if (!department.getTeachers().isEmpty()) {

            throw new ResourceConflictException(
                    "Cannot delete department containing teachers");
        }

        if (!department.getCourses().isEmpty()) {

            throw new ResourceConflictException(
                    "Cannot delete department containing courses");
        }

        departmentRepository.delete(department);
    }


    // Get all students by department
    @Override
    public List<StudentResponseDto> getStudentsByDepartment(Long id) {

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with ID: " + id));

        return department.getStudents()
                .stream()
                .map(studentMapper::toDto)
                .toList();
    }
}
