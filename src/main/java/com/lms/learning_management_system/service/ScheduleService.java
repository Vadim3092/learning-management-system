package com.lms.learning_management_system.service;

import com.lms.learning_management_system.dto.ScheduleRequestDto;
import com.lms.learning_management_system.dto.ScheduleResponseDto;
import com.lms.learning_management_system.entity.Course;
import com.lms.learning_management_system.entity.Group;
import com.lms.learning_management_system.entity.Schedule;
import com.lms.learning_management_system.entity.Teacher;
import com.lms.learning_management_system.exception.NotFoundException;
import com.lms.learning_management_system.mapper.ScheduleMapper;
import com.lms.learning_management_system.repository.CourseRepository;
import com.lms.learning_management_system.repository.GroupRepository;
import com.lms.learning_management_system.repository.ScheduleRepository;
import com.lms.learning_management_system.repository.TeacherRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final ScheduleMapper scheduleMapper;
    private final GroupRepository groupRepository;
    private final TeacherRepository teacherRepository;
    private final CourseRepository courseRepository;

    public ScheduleService(ScheduleRepository scheduleRepository,
                           ScheduleMapper scheduleMapper,
                           GroupRepository groupRepository,
                           TeacherRepository teacherRepository,
                           CourseRepository courseRepository) {
        this.scheduleRepository = scheduleRepository;
        this.scheduleMapper = scheduleMapper;
        this.groupRepository = groupRepository;
        this.teacherRepository = teacherRepository;
        this.courseRepository = courseRepository;
    }

    @Transactional
    public ScheduleResponseDto createSchedule(ScheduleRequestDto requestDto) {
        Schedule schedule = scheduleMapper.toEntity(requestDto);

        Optional<Group> optionalGroup = groupRepository.findById(requestDto.groupId());
        if (optionalGroup.isEmpty()) {
            throw new NotFoundException("Группа с id " + requestDto.groupId() + " не найдена.");
        }
        Group group = optionalGroup.get();

        Optional<Teacher> optionalTeacher = teacherRepository.findById(requestDto.teacherId());
        if (optionalTeacher.isEmpty()) {
            throw new NotFoundException("Учитель с id " + requestDto.teacherId() + " не найден.");
        }
        Teacher teacher = optionalTeacher.get();

        Optional<Course> optionalCourse = courseRepository.findById(requestDto.courseId());
        if (optionalCourse.isEmpty()) {
            throw new NotFoundException("Курс с id " + requestDto.courseId() + " не найден.");
        }
        Course course = optionalCourse.get();

        schedule.setGroup(group);
        schedule.setTeacher(teacher);
        schedule.setCourse(course);

        Schedule saved = scheduleRepository.save(schedule);
        return scheduleMapper.toDto(saved);
    }

    public ScheduleResponseDto getScheduleById(Long id) {
        Optional<Schedule> optionalSchedule = scheduleRepository.findById(id);
        if (optionalSchedule.isEmpty()) {
            throw new NotFoundException("Расписание с id " + id + " не найдено.");
        }
        return scheduleMapper.toDto(optionalSchedule.get());
    }

    public Page<ScheduleResponseDto> getAllSchedules(Pageable pageable) {
        Page<Schedule> page = scheduleRepository.findAll(pageable);
        return page.map(scheduleMapper::toDto);
    }

    @Transactional
    public ScheduleResponseDto updateSchedule(Long id, ScheduleRequestDto updated) {
        Optional<Schedule> optionalSchedule = scheduleRepository.findById(id);
        if (optionalSchedule.isEmpty()) {
            throw new NotFoundException("Расписание с id " + id + " не найдено.");
        }

        Schedule schedule = optionalSchedule.get();

        Optional<Group> optionalGroup = groupRepository.findById(updated.groupId());
        if (optionalGroup.isEmpty()) {
            throw new NotFoundException("Группа с id " + updated.groupId() + " не найдена.");
        }

        Optional<Teacher> optionalTeacher = teacherRepository.findById(updated.teacherId());
        if (optionalTeacher.isEmpty()) {
            throw new NotFoundException("Учитель с id " + updated.teacherId() + " не найден.");
        }

        Optional<Course> optionalCourse = courseRepository.findById(updated.courseId());
        if (optionalCourse.isEmpty()) {
            throw new NotFoundException("Курс с id " + updated.courseId() + " не найден.");
        }

        schedule.setGroup(optionalGroup.get());
        schedule.setTeacher(optionalTeacher.get());
        schedule.setCourse(optionalCourse.get());
        schedule.setStartDate(updated.startDate());
        schedule.setEndDate(updated.endDate());

        Schedule saved = scheduleRepository.save(schedule);
        return scheduleMapper.toDto(saved);
    }

    public void deleteSchedule(Long id) {
        Optional<Schedule> optionalSchedule = scheduleRepository.findById(id);
        if (optionalSchedule.isEmpty()) {
            throw new NotFoundException("Расписание с id " + id + " не найдено.");
        }
        scheduleRepository.delete(optionalSchedule.get());
    }
}
