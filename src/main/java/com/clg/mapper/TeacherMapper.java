package com.clg.mapper;


import com.clg.dto.request.TeacherRequestDto;
import com.clg.dto.response.TeacherResponseDto;
import com.clg.entity.TeacherDetails;
import org.springframework.stereotype.Component;

@Component
public class TeacherMapper {

    // Entity to DTO
    public TeacherResponseDto toDto(TeacherDetails teacher) {

        TeacherResponseDto dto = new TeacherResponseDto();

        dto.setId(teacher.getId());
        dto.setName(teacher.getName());
        dto.setEmail(teacher.getEmail());
        dto.setSpecialization(teacher.getSpecialization());

        dto.setDepartmentId(teacher.getDepartment().getId());
        dto.setDepartmentName(teacher.getDepartment().getDepartmentName());

        return dto;
    }


    // DTO to Entity
    public TeacherDetails toEntity(TeacherRequestDto dto) {

        TeacherDetails teacher = new TeacherDetails();

        teacher.setName(dto.getName());
        teacher.setEmail(dto.getEmail());
        teacher.setSpecialization(dto.getSpecialization());

        return teacher;
    }
}
