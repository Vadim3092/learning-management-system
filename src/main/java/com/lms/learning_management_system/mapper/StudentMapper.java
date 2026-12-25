package com.lms.learning_management_system.mapper;


import com.lms.learning_management_system.dto.StudentRequestDto;
import com.lms.learning_management_system.dto.StudentResponseDto;
import com.lms.learning_management_system.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    StudentResponseDto toDto(Student student);
    @Mapping(target = "groups", ignore = true)
    Student toEntity(StudentRequestDto dto);
}
