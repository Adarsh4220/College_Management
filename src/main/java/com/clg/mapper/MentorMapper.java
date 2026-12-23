package com.clg.mapper;

import com.clg.dto.response.MentorResponseDto;
import com.clg.entity.Mentor;
import org.springframework.stereotype.Component;

@Component
public class MentorMapper {

    // Entity to DTO
    public MentorResponseDto toDto(Mentor mentor) {

        MentorResponseDto dto = new MentorResponseDto();

        dto.setId(mentor.getId());

        dto.setTeacherId(mentor.getTeacher().getId());

        dto.setTeacherName(mentor.getTeacher().getName());

        dto.setEmail(mentor.getTeacher().getEmail());

        dto.setDepartmentName(
                mentor.getTeacher().getDepartment().getDepartmentName());

        return dto;
    }
}