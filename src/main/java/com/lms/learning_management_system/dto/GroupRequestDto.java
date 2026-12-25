package com.lms.learning_management_system.dto;

import jakarta.validation.constraints.NotBlank;

public record GroupRequestDto(@NotBlank(message = "Введите название группы") String name) {
}
