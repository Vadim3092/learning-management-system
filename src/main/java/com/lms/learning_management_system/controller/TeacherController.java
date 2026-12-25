package com.lms.learning_management_system.controller;


import com.lms.learning_management_system.dto.TeacherRequestDto;
import com.lms.learning_management_system.dto.TeacherResponseDto;
import com.lms.learning_management_system.service.TeacherService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Teachers", description = "Управление преподавателями.")
@RestController
@RequestMapping("/api/v1/teachers")
public class TeacherController {

    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @Operation(summary = "Создать преподавателя.")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TeacherResponseDto createTeacher(@Valid @RequestBody TeacherRequestDto requestDto) {
        return teacherService.createTeacher(requestDto);
    }

    @Operation(summary = "Получить преподавателя по id.")
    @GetMapping("/{id}")
    public TeacherResponseDto getTeacherById(@PathVariable Long id) {
        return teacherService.getTeacherById(id);
    }

    @Operation(summary = "Получить всех преподавателей")
    @GetMapping
    public Page<TeacherResponseDto> getAllTeachers(@ParameterObject Pageable pageable) {
        return teacherService.getAllTeachers(pageable);
    }

    @Operation(summary = "Перезаписать преподавателя.")
    @PutMapping("/{id}")
    public TeacherResponseDto updateTeacher(@PathVariable Long id, @Valid @RequestBody TeacherRequestDto requestDto) {
        return teacherService.updateTeacher(id,requestDto);
    }

    @Operation(summary = "Удалить преподавателя.")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTeacher(@PathVariable Long id) {
        teacherService.deleteTeacher(id);
    }
}
