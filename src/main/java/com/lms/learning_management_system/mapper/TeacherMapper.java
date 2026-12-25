package com.lms.learning_management_system.mapper;


import com.lms.learning_management_system.dto.TeacherRequestDto;
import com.lms.learning_management_system.dto.TeacherResponseDto;
import com.lms.learning_management_system.entity.Teacher;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TeacherMapper {

    TeacherResponseDto toDto(Teacher teacher);
    Teacher toEntity(TeacherRequestDto dto);
}
