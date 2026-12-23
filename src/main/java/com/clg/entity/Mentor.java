package com.clg.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name="mentors")
public class Mentor extends BaseEntity{

   @OneToOne
    @JoinColumn(name = "teacher_id",
       nullable = false,
    unique = true)
    private TeacherDetails teacher;

   @OneToMany(mappedBy = "mentor")
    private List<StudentDetails> students = new ArrayList<>();


}
