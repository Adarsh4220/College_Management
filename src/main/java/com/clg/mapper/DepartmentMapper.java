package com.clg.mapper;

import com.clg.dto.request.DepartmentRequestDto;
import com.clg.dto.response.DepartmentResponseDto;
import com.clg.entity.Department;
import org.springframework.stereotype.Component;

@Component
public class DepartmentMapper {

    //entity to dto
    public DepartmentResponseDto toDto(Department department) {
        DepartmentResponseDto departmentDto = new DepartmentResponseDto();
        departmentDto.setId(department.getId());
        departmentDto.setDepartmentName((department.getDepartmentName()));
        departmentDto.setDepartmentCode(department.getDepartmentCode());
        return departmentDto;

    }


    //dto to entity
    public Department toEntity(DepartmentRequestDto departmentDto) {
        Department department = new Department();

        department.setDepartmentName(departmentDto.getDepartmentName());
        department.setDepartmentCode(departmentDto.getDepartmentCode());
        return department;
    }
}
