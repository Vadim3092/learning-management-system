package com.lms.learning_management_system.dto;


public record CourseResponseDto(
        Long id,
        String name,
        String description,
        TeacherResponseDto teacher) {
}
