package com.lms.learning_management_system.service;

import com.lms.learning_management_system.dto.TeacherRequestDto;
import com.lms.learning_management_system.dto.TeacherResponseDto;
import com.lms.learning_management_system.entity.Teacher;
import com.lms.learning_management_system.exception.NotFoundException;
import com.lms.learning_management_system.exception.TeacherHasCoursesException;
import com.lms.learning_management_system.mapper.TeacherMapper;
import com.lms.learning_management_system.repository.TeacherRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TeacherService {

    private final TeacherRepository teacherRepository;
    private final TeacherMapper teacherMapper;


    public TeacherService(TeacherRepository teacherRepository, TeacherMapper teacherMapper) {
        this.teacherRepository = teacherRepository;
        this.teacherMapper = teacherMapper;

    }

    public TeacherResponseDto createTeacher(TeacherRequestDto requestDto) {
        Teacher teacher = teacherMapper.toEntity(requestDto);
        Teacher saved = teacherRepository.save(teacher);

        return teacherMapper.toDto(saved);
    }

    public TeacherResponseDto getTeacherById(Long id) {
        Optional<Teacher> optionalTeacher = teacherRepository.findById(id);
        if(optionalTeacher.isEmpty()) {
            throw new NotFoundException("Учитель с id " + id + " не найден.");
        }
        return teacherMapper.toDto(optionalTeacher.get());
    }

    public Page<TeacherResponseDto> getAllTeachers(Pageable pageable) {
        Page<Teacher> page = teacherRepository.findAll(pageable);

        return page.map(teacherMapper::toDto);
    }

    public TeacherResponseDto updateTeacher(Long id, TeacherRequestDto updated) {
        Optional<Teacher> optionalTeacher = teacherRepository.findById(id);
        if (optionalTeacher.isEmpty()){
            throw  new NotFoundException("Учитель с id " + id + " не найден.");
        }

        Teacher teacher = optionalTeacher.get();

        teacher.setFirstName(updated.firstName());
        teacher.setLastName(updated.lastName());

        Teacher saved = teacherRepository.save(teacher);
        return teacherMapper.toDto(saved);
    }

    public void deleteTeacher(Long id) {
        Optional<Teacher> optionalTeacher = teacherRepository.findById(id);
        if (optionalTeacher.isEmpty()){
            throw new NotFoundException("Учитель с id " + id + " не найден.");
        }

        Teacher teacher = optionalTeacher.get();

        if (!teacher.getCourses().isEmpty()) {
            throw new TeacherHasCoursesException("Нельзя удалить учителя у которого есть курсы.");
        }
        teacherRepository.delete(teacher);
    }
}
