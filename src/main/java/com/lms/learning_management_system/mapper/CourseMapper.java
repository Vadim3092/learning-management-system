package com.lms.learning_management_system.mapper;


import com.lms.learning_management_system.dto.CourseRequestDto;
import com.lms.learning_management_system.dto.CourseResponseDto;
import com.lms.learning_management_system.dto.CourseShortResponseDto;
import com.lms.learning_management_system.entity.Course;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    CourseResponseDto toDto(Course course);
    CourseShortResponseDto toShortDto(Course course);
    @Mapping(target = "teacher", ignore = true)
    Course toEntity(CourseRequestDto dto);

}
