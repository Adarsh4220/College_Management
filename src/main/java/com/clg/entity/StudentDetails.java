package com.clg.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@Table(name="students")
public class StudentDetails extends BaseEntity{
    @Column(nullable = false)
    private String name;

    @Column(nullable = false,unique = true)
    private String usn;

    @Column(unique = true)
    private String email;


    @Column(nullable = false)
    private String phoneNumber;


    @ManyToOne
    @JoinColumn(name="department_id",nullable = false)
    private Department department;

    @ManyToMany
    @JoinTable(
            name = "student_courses",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private Set<Course> courses= new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name  = "mentor_id")
    private Mentor mentor;




}
