package com.lms.learning_management_system.mapper;


import com.lms.learning_management_system.dto.GroupRequestDto;
import com.lms.learning_management_system.dto.GroupResponseDto;
import com.lms.learning_management_system.entity.Group;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GroupMapper {

    GroupResponseDto toDto(Group group);
    Group toEntity(GroupRequestDto dto);
}
