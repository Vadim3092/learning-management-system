package com.lms.learning_management_system.service;


import com.lms.learning_management_system.dto.CourseRequestDto;
import com.lms.learning_management_system.dto.CourseResponseDto;
import com.lms.learning_management_system.entity.Course;
import com.lms.learning_management_system.entity.Teacher;
import com.lms.learning_management_system.exception.NotFoundException;
import com.lms.learning_management_system.mapper.CourseMapper;
import com.lms.learning_management_system.repository.CourseRepository;
import com.lms.learning_management_system.repository.TeacherRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;
    private final TeacherRepository teacherRepository;


    public CourseService(CourseRepository courseRepository, CourseMapper courseMapper, TeacherRepository teacherRepository) {
        this.courseRepository = courseRepository;
        this.courseMapper = courseMapper;
        this.teacherRepository = teacherRepository;
    }

    @Transactional
    public CourseResponseDto createCourse(CourseRequestDto requestDto) {
        Course course = courseMapper.toEntity(requestDto);
        Optional<Teacher> optionalTeacher = teacherRepository.findById(requestDto.teacherId());
        if (optionalTeacher.isEmpty()) {
            throw new NotFoundException("Учитель с id " + requestDto.teacherId() + " не найден.");
        }

        Teacher teacher = optionalTeacher.get();
        course.setTeacher(teacher);



        Course saved = courseRepository.save(course);
        return courseMapper.toDto(saved);
    }

    public CourseResponseDto getCourseById(Long id){
        Optional<Course> optionalCourse = courseRepository.findById(id);
        if (optionalCourse.isEmpty()) {
            throw new NotFoundException("Курс с id " + id + " не найден.");
        }
        return courseMapper.toDto(optionalCourse.get());
    }

    public Page<CourseResponseDto> getAllCourses(Pageable pageable) {
        Page<Course> page = courseRepository.findAll(pageable);

        return page.map(courseMapper::toDto);
    }

    @Transactional
    public CourseResponseDto updateCourse(Long id, CourseRequestDto updated) {
        Optional<Course> optionalCourse = courseRepository.findById(id);
        if (optionalCourse.isEmpty()) {
            throw new NotFoundException("Курс с id " + id + " не найден.");
        }

        Course course = optionalCourse.get();

        course.setName(updated.name());
        course.setDescription(updated.description());

        Optional<Teacher> optionalTeacher = teacherRepository.findById(updated.teacherId());
        if (optionalTeacher.isEmpty()) {
            throw new NotFoundException("Учитель с id " + updated.teacherId() + " не найден.");
        }
        course.setTeacher(optionalTeacher.get());

        Course saved = courseRepository.save(course);
        return courseMapper.toDto(saved);
    }

    public void deleteCourse(Long id) {
        Optional<Course> optionalCourse = courseRepository.findById(id);
        if (optionalCourse.isEmpty()) {
            throw new NotFoundException("Курс с id " + id + " не найден.");
        }

        Course course = optionalCourse.get();
        courseRepository.delete(course);
    }
}
