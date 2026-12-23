package com.clg.service.impl;



import com.clg.dto.request.StudentRequestDto;
import com.clg.dto.response.CourseResponseDto;
import com.clg.dto.response.StudentResponseDto;
import com.clg.exception.ResourceNotFoundException;
import com.clg.exception.ResourceAlreadyExistsException;
import com.clg.exception.BadRequestException;
import com.clg.entity.Course;
import com.clg.entity.StudentDetails;
import com.clg.entity.Department;

import com.clg.mapper.CourseMapper;
import com.clg.mapper.StudentMapper;

import com.clg.repository.CourseRepository;
import com.clg.repository.StudentRepository;
import com.clg.repository.DepartmentRepository;
import com.clg.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    private final DepartmentRepository departmentRepository;

    private final StudentMapper studentMapper;

    private final CourseRepository courseRepository;

    private final CourseMapper courseMapper;


    @Override
    // Create Student

    public StudentResponseDto createStudent(StudentRequestDto dto) {

        if (studentRepository.existsByUsn(dto.getUsn())) {

            throw new ResourceAlreadyExistsException(
                    "Student with this USN already exists");
        }

        if (dto.getEmail() != null &&
                studentRepository.existsByEmail(dto.getEmail())) {

            throw new ResourceAlreadyExistsException(
                    "Student with this email already exists");
        }

        Department department = departmentRepository
                .findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found"));

        StudentDetails student = studentMapper.toEntity(dto);

        student.setDepartment(department);

        StudentDetails savedStudent = studentRepository.save(student);

        return studentMapper.toDto(savedStudent);
    }
    @Override
    @Transactional(readOnly = true)
    public List<StudentResponseDto> getAllStudents() {

        return studentRepository.findAllWithDepartment()
                .stream()
                .map(studentMapper::toDto)
                .toList();
    }

    // Get student by ID
    @Override
    @Transactional(readOnly = true)
    public StudentResponseDto getStudentById(Long id) {

        StudentDetails student = studentRepository
                .findByIdWithDepartment(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with ID: " + id));

        return studentMapper.toDto(student);
    }
     @Override
    // Update student
    public StudentResponseDto updateStudent(Long id, StudentRequestDto dto) {

        StudentDetails student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with ID: " + id));


        // Check duplicate USN only if USN is changed
        if (!Objects.equals(student.getUsn(), dto.getUsn()) &&
                studentRepository.existsByUsn(dto.getUsn())) {

            throw new ResourceAlreadyExistsException(
                    "Student with this USN already exists");
        }

        // Check duplicate email only if email is changed
        if (dto.getEmail() != null &&
                !Objects.equals(student.getEmail(), dto.getEmail()) &&
                studentRepository.existsByEmail(dto.getEmail())) {

            throw new ResourceAlreadyExistsException(
                    "Student with this email already exists");
        }

        if (dto.getDepartmentId() == null) {

            throw new BadRequestException(
                    "Department ID is required");
        }

        Department department = departmentRepository
                .findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with ID: "
                                + dto.getDepartmentId()));

        student.setName(dto.getName());
        student.setUsn(dto.getUsn());
        student.setEmail(dto.getEmail());
        student.setPhoneNumber(dto.getPhoneNumber());
        student.setDepartment(department);

        StudentDetails updatedStudent = studentRepository.save(student);

        return studentMapper.toDto(updatedStudent);
    }
      @Override
    // Delete student
    public void deleteStudent(Long id) {

        StudentDetails student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with ID: " + id));

        studentRepository.delete(student);
    }
      @Override
    // Enroll student in a course
    public String enrollCourse(Long studentId, Long courseId) {

        StudentDetails student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with ID: " + studentId));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Course not found with ID: " + courseId));

        // Check if student is already enrolled
        if (student.getCourses().contains(course)) {

            throw new ResourceAlreadyExistsException(
                    "Student is already enrolled in this course");
        }

        student.getCourses().add(course);

        course.getStudents().add(student);

        studentRepository.save(student);

        return "Student enrolled successfully";
    }
      @Override
    // Get courses of a particular student
    @Transactional(readOnly = true)
    public List<CourseResponseDto> getCoursesByStudent(Long studentId) {

        if (!studentRepository.existsById(studentId)) {

            throw new ResourceNotFoundException(
                    "Student not found with ID: " + studentId);
        }

        return courseRepository.findCoursesByStudent(studentId)
                .stream()
                .map(courseMapper::toDto)
                .toList();
    }
      @Override
    // Remove course from student
    public String removeCourse(Long studentId, Long courseId) {

        StudentDetails student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with ID: " + studentId));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Course not found with ID: " + courseId));

        // Check if student is enrolled in the course
        if (!student.getCourses().contains(course)) {

            throw new BadRequestException(
                    "Student is not enrolled in this course");
        }

        student.getCourses().remove(course);

        course.getStudents().remove(student);

        studentRepository.save(student);

        return "Course removed successfully";
    }
}