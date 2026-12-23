package com.clg.service.impl;

import com.clg.dto.request.CourseRequestDto;
import com.clg.dto.response.CourseResponseDto;
import com.clg.dto.response.StudentResponseDto;
import com.clg.entity.Course;
import com.clg.entity.Department;
import com.clg.mapper.CourseMapper;
import com.clg.mapper.StudentMapper;
import com.clg.repository.CourseRepository;
import com.clg.repository.DepartmentRepository;

import com.clg.exception.ResourceNotFoundException;
import com.clg.exception.ResourceAlreadyExistsException;
import com.clg.exception.ResourceConflictException;

import com.clg.repository.StudentRepository;
import com.clg.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
@Transactional
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    private final DepartmentRepository departmentRepository;

    private final CourseMapper courseMapper;

    private final StudentMapper studentMapper;

    private final StudentRepository studentRepository;

    // Create course
    @Override
    public CourseResponseDto createCourse(CourseRequestDto dto) {


        if (courseRepository.existsByCourseCode(
                dto.getCourseCode())) {

            throw new ResourceAlreadyExistsException(
                    "Course code already exists");
        }

        Department department = departmentRepository
                .findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with ID: "
                                + dto.getDepartmentId()));

        Course course = courseMapper.toEntity(dto);

        course.setDepartment(department);

        return courseMapper.toDto(
                courseRepository.save(course));
    }

     @Override
    // Get all courses
    public List<CourseResponseDto> getAllCourses() {

        return courseRepository.findAllWithDepartment()
                .stream()
                .map(courseMapper::toDto)
                .toList();
    }

    @Override
    // Get course by ID
    public CourseResponseDto getCourseById(Long id) {

        Course course = courseRepository.findByIdWithDepartment(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Course not found with ID: " + id));

        return courseMapper.toDto(course);
    }

    @Override
    // Update course
    public CourseResponseDto updateCourse(Long id, CourseRequestDto dto) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Course not found with ID: " + id));



        if (!Objects.equals(course.getCourseCode(),
                dto.getCourseCode()) &&
                courseRepository.existsByCourseCode(
                        dto.getCourseCode())) {

            throw new ResourceAlreadyExistsException(
                    "Course code already exists");
        }

        Department department = departmentRepository
                .findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with ID: "
                                + dto.getDepartmentId()));

        course.setCourseName(dto.getCourseName());
        course.setCourseCode(dto.getCourseCode());
        course.setCredits(dto.getCredits());
        course.setDepartment(department);

        return courseMapper.toDto(
                courseRepository.save(course));
    }


    // Delete course
    @Override
    public void deleteCourse(Long id) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Course not found with ID: " + id));

        if (!course.getStudents().isEmpty()) {

            throw new ResourceConflictException(
                    "Students are enrolled in this course");
        }

        courseRepository.delete(course);
    }


    // Get students enrolled in a course
    @Override
    public List<StudentResponseDto> getStudentsByCourse(Long courseId) {

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Course not found with ID: " + courseId));

        return course.getStudents()
                .stream()
                .map(studentMapper::toDto)
                .toList();
    }

}
