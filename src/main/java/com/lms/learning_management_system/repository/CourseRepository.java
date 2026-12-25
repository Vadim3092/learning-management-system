package com.lms.learning_management_system.repository;

import com.lms.learning_management_system.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> id(Long id);
}
