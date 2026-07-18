package com.academicpulse.repository;

import com.academicpulse.model.Semester;
import com.academicpulse.model.StudentProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SemesterRepository extends JpaRepository<Semester, Long> {
    List<Semester> findByStudentProfile(StudentProfile profile);
}
