package com.lms.learning_management_system.dto;

import java.time.LocalDate;

public record ScheduleResponseDto(
        Long id,
        GroupResponseDto group,
        TeacherResponseDto teacher,
        CourseShortResponseDto course,
        LocalDate startDate,
        LocalDate endDate) {
}
