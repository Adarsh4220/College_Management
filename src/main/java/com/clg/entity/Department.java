package com.clg.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name="department")
public class Department extends BaseEntity{

    @Column(nullable = false)
    private String departmentName;

    @Column(nullable = false , unique = true)
    private String departmentCode;

    @OneToMany(mappedBy = "department")
    private List<StudentDetails> students = new ArrayList<>();

    @OneToMany(mappedBy = "department")
    private List<Course> courses = new ArrayList<>();

    @OneToMany(mappedBy = "department")
    private List<TeacherDetails> teachers = new ArrayList<>();


}
