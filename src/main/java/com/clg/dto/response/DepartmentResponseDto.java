package com.clg.dto.response;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class DepartmentResponseDto {
    private Long id;

    private String departmentName;

    private String departmentCode;

}
