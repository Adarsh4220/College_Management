package com.clg.dto.response;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class MentorResponseDto {

    private Long id;

    private Long teacherId;

    private String teacherName;

    private String email;

    private String departmentName;
}
