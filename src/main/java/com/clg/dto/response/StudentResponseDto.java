package com.clg.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentResponseDto {

    private Long id;

    private String name;

    private String usn;

    private String email;

    private String phoneNumber;

    private Long departmentId;

    private String departmentName;
}
