package com.lms.learning_management_system.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.Set;

public record StudentRequestDto(@NotBlank(message = "Введите имя") String firstName,
                                @NotBlank(message = "Введите фамилию") String lastName,
                                @NotEmpty(message = "Студент должен состоять хотя бы в одной группе") Set<Long> groupIds) {
}
