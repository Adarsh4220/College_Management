package com.clg.dto.response;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CourseResponseDto {
    private Long id;

    private String courseName;

    private String courseCode;

    private int credits;

    private Long departmentId;

    private String departmentName;
}
