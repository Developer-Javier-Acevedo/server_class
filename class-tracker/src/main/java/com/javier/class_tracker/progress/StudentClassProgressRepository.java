package com.javier.class_tracker.progress;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentClassProgressRepository extends JpaRepository<StudentClassProgress, Long> {

     List<StudentClassProgress> findByStudent_Id(Long studentId);
    
}
