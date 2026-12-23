package com.clg.repository;



import com.clg.entity.TeacherDetails;
import com.clg.entity.TeacherDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TeacherRepository
        extends JpaRepository<TeacherDetails, Long> {

    List<TeacherDetails> findByDepartmentId(Long departmentId);
    boolean existsByEmail(String email);
    @Query("select t from TeacherDetails  t join  fetch  t.department")
    List<TeacherDetails>  findAllWithDepartment();
}
