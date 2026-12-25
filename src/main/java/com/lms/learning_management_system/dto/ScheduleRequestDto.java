package com.lms.learning_management_system.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record ScheduleRequestDto(@NotNull(message = "Группа должна быть указана") Long groupId,
                                 @NotNull(message = "Учитель должен быть указан") Long teacherId,
                                 @NotNull(message = "Курс должен быть указан") Long courseId,
                                 @NotNull(message = "Заполните дату начала курса") LocalDate startDate,
                                 @NotNull(message = "Заполните дату окончания курса") LocalDate endDate ) {
}
