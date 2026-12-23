package com.clg.service.impl;

import com.clg.dto.request.TeacherRequestDto;
import com.clg.dto.response.TeacherResponseDto;
import com.clg.entity.TeacherDetails;
import com.clg.entity.Department;
import com.clg.mapper.TeacherMapper;
import com.clg.repository.TeacherRepository;
import com.clg.repository.DepartmentRepository;

import com.clg.exception.ResourceNotFoundException;
import com.clg.exception.ResourceAlreadyExistsException;
import com.clg.exception.ResourceConflictException;
import com.clg.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
@Transactional
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;

    private final DepartmentRepository departmentRepository;

    private final TeacherMapper teacherMapper;


    // Create teacher
    @Override
    public TeacherResponseDto createTeacher(TeacherRequestDto dto) {



        if (teacherRepository.existsByEmail(dto.getEmail())) {

            throw new ResourceAlreadyExistsException(
                    "Teacher with this email already exists");
        }

        Department department = departmentRepository
                .findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with ID: "
                                + dto.getDepartmentId()));

        TeacherDetails teacher = teacherMapper.toEntity(dto);

        teacher.setDepartment(department);

        return teacherMapper.toDto(
                teacherRepository.save(teacher));
    }


    // Get all teachers
    @Override
    public List<TeacherResponseDto> getAllTeachers() {

        return teacherRepository.findAll()
                .stream()
                .map(teacherMapper::toDto)
                .toList();
    }


    // Get teacher by ID
    @Override
    public TeacherResponseDto getTeacherById(Long id) {

        TeacherDetails teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Teacher not found with ID: " + id));

        return teacherMapper.toDto(teacher);
    }


    // Update teacher
    @Override
    public TeacherResponseDto updateTeacher(Long id, TeacherRequestDto dto) {

        TeacherDetails teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Teacher not found with ID: " + id));



        if (!Objects.equals(teacher.getEmail(), dto.getEmail()) &&
                teacherRepository.existsByEmail(dto.getEmail())) {

            throw new ResourceAlreadyExistsException(
                    "Teacher with this email already exists");
        }

        Department department = departmentRepository
                .findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with ID: "
                                + dto.getDepartmentId()));

        teacher.setName(dto.getName());
        teacher.setEmail(dto.getEmail());
        teacher.setSpecialization(dto.getSpecialization());
        teacher.setDepartment(department);

        return teacherMapper.toDto(
                teacherRepository.save(teacher));
    }


    // Delete teacher
    @Override
    public void deleteTeacher(Long id) {

        TeacherDetails teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Teacher not found with ID: " + id));

        if (teacher.getMentor() != null) {

            throw new ResourceConflictException(
                    "Teacher is assigned as a mentor");
        }

        teacherRepository.delete(teacher);
    }


    // Get teachers by department
    @Override
    public List<TeacherResponseDto> getTeachersByDepartment(
            Long departmentId) {

        if (!departmentRepository.existsById(departmentId)) {

            throw new ResourceNotFoundException(
                    "Department not found with ID: " + departmentId);
        }

        return teacherRepository.findByDepartmentId(departmentId)
                .stream()
                .map(teacherMapper::toDto)
                .toList();
    }


    // JOIN FETCH
    @Override
    public List<TeacherResponseDto> getAllTeachersOptimized() {

        return teacherRepository.findAllWithDepartment()
                .stream()
                .map(teacherMapper::toDto)
                .toList();
    }



}
