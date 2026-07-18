package com.academicpulse.repository;

import com.academicpulse.model.StudentProfile;
import com.academicpulse.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentProfileRepository extends JpaRepository<StudentProfile, Long> {
    StudentProfile findByUser(User user);
}
