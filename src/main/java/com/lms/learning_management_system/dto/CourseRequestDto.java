package com.lms.learning_management_system.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public record CourseRequestDto(@NotBlank(message = "Введите название курса") String name,
                               @NotBlank(message = "Введите описание") String description,
                               @NotNull(message = "Учитель должен быть указан") Long teacherId) {
}
