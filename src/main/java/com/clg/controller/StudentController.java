package com.clg.controller;



import com.clg.dto.request.StudentRequestDto;
import com.clg.dto.response.CourseResponseDto;
import com.clg.dto.response.MentorResponseDto;
import com.clg.dto.response.StudentResponseDto;
import com.clg.service.MentorService;
import com.clg.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;
    private final MentorService mentorService;


    @PostMapping
    public ResponseEntity<StudentResponseDto> createStudent(
            @Valid @RequestBody StudentRequestDto dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(studentService.createStudent(dto));
    }

    @GetMapping
    public ResponseEntity<List<StudentResponseDto>> getAllStudents() {

        return ResponseEntity.ok(
                studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDto> getStudentById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                studentService.getStudentById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDto> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentRequestDto dto) {

        return ResponseEntity.ok(
                studentService.updateStudent(id, dto));
    }


    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {

        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{studentId}/courses/{courseId}")
    public ResponseEntity<String> enrollCourse(
            @PathVariable Long studentId,
            @PathVariable Long courseId) {

        return ResponseEntity.ok( studentService.enrollCourse(studentId, courseId));
    }


    @GetMapping("/{studentId}/courses")
    public ResponseEntity<List<CourseResponseDto>> getCoursesByStudent(
            @PathVariable Long studentId) {

        return ResponseEntity.ok( studentService.getCoursesByStudent(studentId));
    }


    @DeleteMapping("/{studentId}/courses/{courseId}")
    public ResponseEntity<String> removeCourse(
            @PathVariable Long studentId,
            @PathVariable Long courseId) {

        return ResponseEntity.ok(studentService.removeCourse(studentId, courseId));
    }

    @GetMapping("/{id}/mentor")
    public ResponseEntity<MentorResponseDto> getMentorByStudent(@PathVariable Long id) {

        return ResponseEntity.ok( mentorService.getMentorByStudent(id));
    }
}
