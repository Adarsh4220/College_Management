package com.clg.mapper;

import com.clg.dto.request.StudentRequestDto;
import com.clg.dto.response.StudentResponseDto;
import com.clg.entity.StudentDetails;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {
    public StudentResponseDto toDto(StudentDetails student){
        StudentResponseDto studentDto = new StudentResponseDto();
        studentDto.setId(student.getId());
        studentDto.setName(student.getName());
        studentDto.setEmail(student.getEmail());
        studentDto.setPhoneNumber(student.getPhoneNumber());

        studentDto.setDepartmentId(student.getDepartment().getId());
        studentDto.setDepartmentName(student.getDepartment().getDepartmentName());

        return studentDto;

    }

    public StudentDetails toEntity(StudentRequestDto dto) {

        StudentDetails student = new StudentDetails();

        student.setName(dto.getName());
        student.setUsn(dto.getUsn());
        student.setEmail(dto.getEmail());
        student.setPhoneNumber(dto.getPhoneNumber());

        return student;
    }
}
