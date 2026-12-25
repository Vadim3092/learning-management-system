package com.lms.learning_management_system.controller;


import com.lms.learning_management_system.dto.CourseRequestDto;
import com.lms.learning_management_system.dto.CourseResponseDto;
import com.lms.learning_management_system.service.CourseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Courses", description = "Управление курсами.")
@RestController
@RequestMapping("/api/v1/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;

    }

    @Operation(summary = "Создать курс.")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CourseResponseDto createCourse(@Valid @RequestBody CourseRequestDto requestDto) {
        return courseService.createCourse(requestDto);
    }

    @Operation(summary = "Получить курс по id.")
    @GetMapping("/{id}")
    public CourseResponseDto getCourseById(@PathVariable Long id) {
        return courseService.getCourseById(id);
    }

    @Operation(summary = "Получить все курсы.")
    @GetMapping
    public Page<CourseResponseDto> getAllCourses(@ParameterObject Pageable pageable) {
        return courseService.getAllCourses(pageable);
    }

    @Operation(summary = "Переписать курс.")
    @PutMapping("/{id}")
    public CourseResponseDto updateCourse(@PathVariable Long id, @Valid @RequestBody CourseRequestDto requestDto) {
        return courseService.updateCourse(id,requestDto);
    }

    @Operation(summary = "Удалить курс.")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
    }
}
