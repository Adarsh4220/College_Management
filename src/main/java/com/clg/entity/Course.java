package com.clg.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@Table(name = "courses")
public class Course extends BaseEntity{

    @Column(nullable = false)
    private String courseCode;

    @Column(nullable = false)
    private String courseName;

    private int credits;

    @ManyToOne
    @JoinColumn(name="department_id",nullable = false)
    private Department department;

    @ManyToMany(mappedBy = "courses")
    private Set<StudentDetails> students= new HashSet<>();




}
