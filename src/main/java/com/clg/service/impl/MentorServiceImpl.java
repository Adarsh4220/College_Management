package com.clg.service.impl;



import com.clg.dto.request.MentorRequestDto;
import com.clg.dto.response.MentorResponseDto;
import com.clg.dto.response.StudentResponseDto;
import com.clg.entity.Mentor;
import com.clg.entity.TeacherDetails;
import com.clg.entity.StudentDetails;

import com.clg.mapper.MentorMapper;
import com.clg.mapper.StudentMapper;

import com.clg.repository.MentorRepository;
import com.clg.repository.TeacherRepository;
import com.clg.repository.StudentRepository;

import com.clg.exception.ResourceNotFoundException;
import com.clg.exception.ResourceAlreadyExistsException;
import com.clg.exception.ResourceConflictException;
import com.clg.exception.BadRequestException;
import com.clg.service.MentorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MentorServiceImpl implements MentorService {

    private final MentorRepository mentorRepository;

    private final TeacherRepository teacherRepository;

    private final StudentRepository studentRepository;

    private final MentorMapper mentorMapper;

    private final StudentMapper studentMapper;


    // Create mentor
    @Override
    public MentorResponseDto createMentor(MentorRequestDto dto) {

        if (dto.getTeacherId() == null) {

            throw new BadRequestException(
                    "Teacher ID is required");
        }

        TeacherDetails teacher = teacherRepository
                .findById(dto.getTeacherId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Teacher not found with ID: "
                                + dto.getTeacherId()));

        if (mentorRepository.existsByTeacherId(
                dto.getTeacherId())) {

            throw new ResourceAlreadyExistsException(
                    "Teacher is already a mentor");
        }

        Mentor mentor = new Mentor();

        mentor.setTeacher(teacher);

        teacher.setMentor(mentor);

        return mentorMapper.toDto(
                mentorRepository.save(mentor));
    }


    // Get all mentors
    @Override
    public List<MentorResponseDto> getAllMentors() {

        return mentorRepository.findAll()
                .stream()
                .map(mentorMapper::toDto)
                .toList();
    }


    // Get mentor by ID
    public MentorResponseDto getMentorById(Long id) {

        Mentor mentor = mentorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Mentor not found with ID: " + id));

        return mentorMapper.toDto(mentor);
    }


    // Delete mentor
    @Override
    public void deleteMentor(Long id) {

        Mentor mentor = mentorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Mentor not found with ID: " + id));

        if (!mentor.getStudents().isEmpty()) {

            throw new ResourceConflictException(
                    "Students are assigned to this mentor");
        }

        mentor.getTeacher().setMentor(null);

        mentorRepository.delete(mentor);
    }


    // Assign student to mentor
    @Override
    public String assignStudent(Long mentorId, Long studentId) {

        Mentor mentor = mentorRepository.findById(mentorId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Mentor not found with ID: " + mentorId));

        StudentDetails student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with ID: " + studentId));

        if (student.getMentor() != null &&
                student.getMentor().getId().equals(mentorId)) {

            throw new ResourceAlreadyExistsException(
                    "Student is already assigned to this mentor");
        }

        // Remove student from previous mentor
        if (student.getMentor() != null) {

            student.getMentor().getStudents().remove(student);
        }

        student.setMentor(mentor);

        mentor.getStudents().add(student);

        studentRepository.save(student);

        return "Mentor assigned successfully";
    }


    // Get students by mentor
    @Override
    public List<StudentResponseDto> getStudentsByMentor(Long mentorId) {

        Mentor mentor = mentorRepository.findById(mentorId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Mentor not found with ID: " + mentorId));

        return mentor.getStudents()
                .stream()
                .map(studentMapper::toDto)
                .toList();
    }


    // Get student's mentor
    @Override
    public MentorResponseDto getMentorByStudent(Long studentId) {

        StudentDetails student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with ID: " + studentId));

        if (student.getMentor() == null) {

            throw new ResourceNotFoundException(
                    "Student has no assigned mentor");
        }

        return mentorMapper.toDto(student.getMentor());
    }


    // Remove student from mentor
    @Override
    public String removeStudent(Long mentorId, Long studentId) {

        Mentor mentor = mentorRepository.findById(mentorId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Mentor not found with ID: " + mentorId));

        StudentDetails student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with ID: " + studentId));

        if (student.getMentor() == null ||
                !student.getMentor().getId().equals(mentorId)) {

            throw new BadRequestException(
                    "Student is not assigned to this mentor");
        }

        mentor.getStudents().remove(student);

        student.setMentor(null);

        studentRepository.save(student);

        return "Mentor assignment removed successfully";
    }
}