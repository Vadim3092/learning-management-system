package com.lms.learning_management_system.service;


import com.lms.learning_management_system.dto.GroupRequestDto;
import com.lms.learning_management_system.dto.GroupResponseDto;
import com.lms.learning_management_system.entity.Group;
import com.lms.learning_management_system.exception.GroupHasSchedulesException;
import com.lms.learning_management_system.exception.GroupHasStudentsException;
import com.lms.learning_management_system.exception.NotFoundException;
import com.lms.learning_management_system.mapper.GroupMapper;
import com.lms.learning_management_system.repository.GroupRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class GroupService {

    private final GroupRepository groupRepository;
    private final GroupMapper groupMapper;


    public GroupService(GroupRepository groupRepository, GroupMapper groupMapper) {
        this.groupRepository = groupRepository;
        this.groupMapper = groupMapper;
    }

    public GroupResponseDto createGroup(GroupRequestDto requestDto) {
        Group group = groupMapper.toEntity(requestDto);
        Group saved = groupRepository.save(group);

        return groupMapper.toDto(saved);
    }

    public GroupResponseDto getGroupById(Long id) {
        Optional<Group> optionalGroup = groupRepository.findById(id);
        if (optionalGroup.isEmpty()) {
            throw new NotFoundException("Группы с id " + id + " не существует");
        }
        return groupMapper.toDto(optionalGroup.get());
    }

    public Page<GroupResponseDto> getAllGroups(Pageable pageable) {
        Page<Group> page = groupRepository.findAll(pageable);

        return page.map(groupMapper::toDto);
    }

    public GroupResponseDto updateGroup(Long id, GroupRequestDto updated) {
        Optional<Group> optionalGroup = groupRepository.findById(id);
        if (optionalGroup.isEmpty()){
            throw  new NotFoundException("Группа с id " + id + " не найдена");
        }

        Group group = optionalGroup.get();

        group.setName(updated.name());

        Group saved = groupRepository.save(group);
        return groupMapper.toDto(saved);
    }

    public void deleteGroup(Long id) {
        Optional<Group> optionalGroup = groupRepository.findById(id);
        if (optionalGroup.isEmpty()){
            throw new NotFoundException("Группа с id " + id + " не найдена");
        }

        Group group = optionalGroup.get();

        if (!group.getSchedules().isEmpty()) {
            throw new GroupHasSchedulesException("Нельзя удалить группу: у нее есть расписания");
        } else if (!group.getStudents().isEmpty()) {
            throw new GroupHasStudentsException("Нельзя удалить группу пока в ней есть список студентов");
        }
        groupRepository.delete(group);
    }
}
