package com.clg.controller;

import com.clg.dto.request.MentorRequestDto;
import com.clg.dto.response.MentorResponseDto;
import com.clg.dto.response.StudentResponseDto;
import com.clg.service.MentorService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mentors")
@RequiredArgsConstructor
public class MentorController {

    private final MentorService mentorService;

    @PostMapping
    public ResponseEntity<MentorResponseDto> createMentor(
            @Valid @RequestBody MentorRequestDto dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mentorService.createMentor(dto));
    }

    @GetMapping
    public ResponseEntity<List<MentorResponseDto>> getAllMentors() {

        return ResponseEntity.ok(
                mentorService.getAllMentors());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MentorResponseDto> getMentorById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                mentorService.getMentorById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMentor(
            @PathVariable Long id) {

        mentorService.deleteMentor(id);

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{mentorId}/students/{studentId}")
    public ResponseEntity<String> assignStudent(
            @PathVariable Long mentorId,
            @PathVariable Long studentId) {

        return ResponseEntity.ok(
                mentorService.assignStudent(mentorId, studentId));
    }

    @GetMapping("/{id}/students")
    public ResponseEntity<List<StudentResponseDto>> getStudentsByMentor(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                mentorService.getStudentsByMentor(id));
    }

    @DeleteMapping("/{mentorId}/students/{studentId}")
    public ResponseEntity<String> removeStudent(
            @PathVariable Long mentorId,
            @PathVariable Long studentId) {

        return ResponseEntity.ok(
                mentorService.removeStudent(mentorId, studentId));
    }
}