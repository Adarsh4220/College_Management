package com.clg.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name="teachers")
public class TeacherDetails extends BaseEntity{

    @Column(nullable = false)
    private String name;

    @Column(unique=true,nullable = false)
    private String email;

    private String specialization;

    @ManyToOne(fetch= FetchType.LAZY)
    @JoinColumn(name="department_id",nullable=false)
    private Department department;

    @OneToOne(mappedBy ="teacher")
    private Mentor mentor;



}
