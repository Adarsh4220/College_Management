package com.clg.repository;


import com.clg.entity.Mentor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MentorRepository
        extends JpaRepository<Mentor, Long> {

    boolean existsByTeacherId(Long teacherId);
}
