package com.clg.dto.response;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class TeacherResponseDto {
    private Long id;

    private String name;

    private String email;

    private String specialization;

    private Long departmentId;

    private String departmentName;
}
