package com.lms.learning_management_system.handler;


import com.lms.learning_management_system.exception.GroupHasSchedulesException;
import com.lms.learning_management_system.exception.GroupHasStudentsException;
import com.lms.learning_management_system.exception.TeacherHasCoursesException;
import com.lms.learning_management_system.exception.NotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Map<String, String>> handleNotFound(NotFoundException exception) {
        return ResponseEntity.status(404).body(Map.of("error", exception.getMessage()));
    }

    @ExceptionHandler(TeacherHasCoursesException.class)
    public ResponseEntity<Map<String, String>> handleHasCourse(TeacherHasCoursesException exception) {
        return ResponseEntity.status(409).body(Map.of("error", exception.getMessage()));
    }

    @ExceptionHandler(GroupHasStudentsException.class)
    public ResponseEntity<Map<String, String>> handleHasStudent(GroupHasStudentsException exception) {
        return ResponseEntity.status(409).body(Map.of("error", exception.getMessage()));
    }

    @ExceptionHandler(GroupHasSchedulesException.class)
    public ResponseEntity<Map<String, String>> handleHasSchedule(GroupHasSchedulesException exception) {
        return ResponseEntity.status(409).body(Map.of("error", exception.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, List<String>>> handleValidationExceptions(MethodArgumentNotValidException exception) {
        List<String> errors = exception.getBindingResult().getFieldErrors()
                .stream()
                .map(error -> error.getDefaultMessage())
                .toList();
        return ResponseEntity.status(400).body(Map.of("errors", errors));
    }
}
