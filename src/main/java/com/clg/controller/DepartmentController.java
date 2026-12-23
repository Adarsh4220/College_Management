package com.clg.controller;

import com.clg.dto.request.DepartmentRequestDto;
import com.clg.dto.response.DepartmentResponseDto;
import com.clg.dto.response.StudentResponseDto;
import com.clg.dto.response.TeacherResponseDto;
import com.clg.service.DepartmentService;
import com.clg.service.TeacherService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    private final TeacherService teacherService;

    @PostMapping
    public ResponseEntity<DepartmentResponseDto> createDepartment(
            @Valid @RequestBody DepartmentRequestDto dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(departmentService.createDepartment(dto));
    }

    @GetMapping
    public ResponseEntity<List<DepartmentResponseDto>> getAllDepartments() {

        return ResponseEntity.ok(
                departmentService.getAllDepartments());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartmentResponseDto> getDepartmentById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                departmentService.getDepartmentById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DepartmentResponseDto> updateDepartment(
            @PathVariable Long id,
            @Valid @RequestBody DepartmentRequestDto dto) {

        return ResponseEntity.ok(
                departmentService.updateDepartment(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDepartment(
            @PathVariable Long id) {

        departmentService.deleteDepartment(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/students")
    public ResponseEntity<List<StudentResponseDto>> getStudentsByDepartment(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                departmentService.getStudentsByDepartment(id));
    }

    @GetMapping("/{id}/teachers")
    public ResponseEntity<List<TeacherResponseDto>> getTeachersByDepartment(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                teacherService.getTeachersByDepartment(id));
    }
}