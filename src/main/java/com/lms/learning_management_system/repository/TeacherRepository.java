package com.lms.learning_management_system.repository;

import com.lms.learning_management_system.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {
    List<Teacher> id(Long id);
}
