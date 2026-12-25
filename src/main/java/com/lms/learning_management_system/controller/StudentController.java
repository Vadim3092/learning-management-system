package com.lms.learning_management_system.controller;


import com.lms.learning_management_system.dto.StudentRequestDto;
import com.lms.learning_management_system.dto.StudentResponseDto;
import com.lms.learning_management_system.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Students", description = "Управление студентами.")
@RestController
@RequestMapping("/api/v1/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @Operation(summary = "Создать студента.")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentResponseDto createStudent(@Valid @RequestBody StudentRequestDto requestDto) {
        return studentService.createStudent(requestDto);
    }

    @Operation(summary = "Получить студента по id.")
    @GetMapping("/{id}")
    public StudentResponseDto getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    @Operation(summary = "Получить всех студентов.")
    @GetMapping
    public Page<StudentResponseDto> getAllStudents(@ParameterObject Pageable pageable) {
        return studentService.getAllStudents(pageable);
    }

    @Operation(summary = "Перезаписать студента.")
    @PutMapping("/{id}")
    public StudentResponseDto updateStudent(@PathVariable Long id, @Valid @RequestBody StudentRequestDto requestDto) {
        return studentService.updateStudent(id,requestDto);
    }

    @Operation(summary = "Удалить студента.")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }
}
