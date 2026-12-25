package com.lms.learning_management_system.mapper;


import com.lms.learning_management_system.dto.ScheduleRequestDto;
import com.lms.learning_management_system.dto.ScheduleResponseDto;
import com.lms.learning_management_system.entity.Schedule;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ScheduleMapper {

    ScheduleResponseDto toDto(Schedule schedule);
    @Mapping(target = "group", ignore = true)
    @Mapping(target = "teacher", ignore = true)
    @Mapping(target = "course", ignore = true)
    Schedule toEntity(ScheduleRequestDto dto);
}
