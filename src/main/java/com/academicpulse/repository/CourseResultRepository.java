package com.academicpulse.repository;

import com.academicpulse.model.CourseResult;
import com.academicpulse.model.Semester;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CourseResultRepository extends JpaRepository<CourseResult, Long> {
    List<CourseResult> findBySemester(Semester semester);
}
