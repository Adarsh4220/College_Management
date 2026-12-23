
package com.clg.mapper;

import com.clg.dto.request.CourseRequestDto;
import com.clg.dto.response.CourseResponseDto;
import com.clg.entity.Course;
import org.springframework.stereotype.Component;

@Component
public class CourseMapper {

    // Entity to DTO
    public CourseResponseDto toDto(Course course) {

        CourseResponseDto dto = new CourseResponseDto();

        dto.setId(course.getId());
        dto.setCourseName(course.getCourseName());
        dto.setCourseCode(course.getCourseCode());
        dto.setCredits(course.getCredits());

        dto.setDepartmentId(course.getDepartment().getId());
        dto.setDepartmentName(course.getDepartment().getDepartmentName());

        return dto;
    }

    // DTO to Entity
    public Course toEntity(CourseRequestDto dto) {

        Course course = new Course();

        course.setCourseName(dto.getCourseName());
        course.setCourseCode(dto.getCourseCode());
        course.setCredits(dto.getCredits());

        return course;
    }
}
