package com.clg.service;

import com.clg.dto.request.MentorRequestDto;
import com.clg.dto.response.MentorResponseDto;
import com.clg.dto.response.StudentResponseDto;

import java.util.List;

public interface MentorService {


    // Create mentor
     MentorResponseDto createMentor(MentorRequestDto dto);

    // Get all mentors
       List<MentorResponseDto> getAllMentors();

    // Get mentor by ID
        MentorResponseDto getMentorById(Long id);

    // Delete mentor
         void deleteMentor(Long id) ;

    // Assign student to mentor
      String assignStudent(Long mentorId, Long studentId);

    // Get students by mentor
       List<StudentResponseDto> getStudentsByMentor(Long mentorId);

    // Get student's mentor
        MentorResponseDto getMentorByStudent(Long studentId) ;

    // Remove student from mentor
        String removeStudent(Long mentorId, Long studentId);
}