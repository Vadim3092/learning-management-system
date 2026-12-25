package com.lms.learning_management_system.service;


import com.lms.learning_management_system.dto.StudentRequestDto;
import com.lms.learning_management_system.dto.StudentResponseDto;
import com.lms.learning_management_system.entity.Group;
import com.lms.learning_management_system.entity.Student;
import com.lms.learning_management_system.exception.NotFoundException;
import com.lms.learning_management_system.mapper.StudentMapper;
import com.lms.learning_management_system.repository.GroupRepository;
import com.lms.learning_management_system.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;
    private final GroupRepository groupRepository;

    public StudentService(StudentRepository studentRepository, StudentMapper studentMapper, GroupRepository groupRepository) {
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
        this.groupRepository = groupRepository;
    }

    @Transactional
    public StudentResponseDto createStudent(StudentRequestDto requestDto) {
        Student student = studentMapper.toEntity(requestDto);

        Set<Group> groups = new HashSet<>(groupRepository.findAllById(requestDto.groupIds()));
        if (groups.size() != requestDto.groupIds().size()) {
            throw new NotFoundException("Некоторые группы не найдены.");
        }

        student.setGroups(groups);

        Student saved = studentRepository.save(student);
        return studentMapper.toDto(saved);
    }

    public StudentResponseDto getStudentById(Long id) {
        Optional<Student> optionalStudent = studentRepository.findById(id);
        if (optionalStudent.isEmpty()) {
            throw new NotFoundException("Студент с id " + id + " не найден.");
        }
        return studentMapper.toDto(optionalStudent.get());
    }

    public Page<StudentResponseDto> getAllStudents(Pageable pageable) {
        Page<Student> page = studentRepository.findAll(pageable);
        return page.map(studentMapper::toDto);
    }

    @Transactional
    public StudentResponseDto updateStudent(Long id, StudentRequestDto updated) {
        Optional<Student> optionalStudent = studentRepository.findById(id);
        if (optionalStudent.isEmpty()) {
            throw new NotFoundException("Студент с id " + id + " не найден.");
        }

        Student student = optionalStudent.get();
        student.setFirstName(updated.firstName());
        student.setLastName(updated.lastName());

        Set<Group> groups = new HashSet<>(groupRepository.findAllById(updated.groupIds()));
        if (groups.size() != updated.groupIds().size()) {
            throw new NotFoundException("Некоторые группы не найдены.");
        }
        student.setGroups(groups);

        Student saved = studentRepository.save(student);
        return studentMapper.toDto(saved);
    }

    public void deleteStudent(Long id) {
        Optional<Student> optionalStudent = studentRepository.findById(id);
        if (optionalStudent.isEmpty()) {
            throw new NotFoundException("Студент с id " + id + " не найден.");
        }
        studentRepository.delete(optionalStudent.get());
    }
}
