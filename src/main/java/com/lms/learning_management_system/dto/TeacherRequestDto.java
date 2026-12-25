package com.lms.learning_management_system.dto;

import jakarta.validation.constraints.NotBlank;

public record TeacherRequestDto(@NotBlank(message = "Введите имя") String firstName,
                                @NotBlank(message = "Введите фамилию") String lastName) {
}
