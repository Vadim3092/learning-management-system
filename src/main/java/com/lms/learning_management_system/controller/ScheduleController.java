package com.lms.learning_management_system.controller;


import com.lms.learning_management_system.dto.ScheduleRequestDto;
import com.lms.learning_management_system.dto.ScheduleResponseDto;
import com.lms.learning_management_system.service.ScheduleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Schedules", description = "Управление расписанием.")
@RestController
@RequestMapping("/api/v1/schedules")
public class ScheduleController {

    private final ScheduleService scheduleService;

    public ScheduleController(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    @Operation(summary = "Создать расписание.")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ScheduleResponseDto createSchedule(@Valid @RequestBody ScheduleRequestDto requestDto) {
        return scheduleService.createSchedule(requestDto);
    }

    @Operation(summary = "Получить расписание по id.")
    @GetMapping("/{id}")
    public ScheduleResponseDto getScheduleById(@PathVariable Long id) {
        return scheduleService.getScheduleById(id);
    }

    @Operation(summary = "Получить расписание полностью.")
    @GetMapping
    public Page<ScheduleResponseDto> getAllSchedules(@ParameterObject Pageable pageable) {
        return scheduleService.getAllSchedules(pageable);
    }

    @Operation(summary = "Переписать расписание.")
    @PutMapping("/{id}")
    public ScheduleResponseDto updateSchedule(@PathVariable Long id, @Valid @RequestBody ScheduleRequestDto requestDto ) {
        return scheduleService.updateSchedule(id, requestDto);
    }

    @Operation(summary = "Удалить расписание.")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSchedule(@PathVariable Long id) {
        scheduleService.deleteSchedule(id);

    }



}
