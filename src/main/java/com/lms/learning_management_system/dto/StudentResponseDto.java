package com.lms.learning_management_system.dto;

import java.util.Set;

public record StudentResponseDto(
        Long id,
        String firstName,
        String lastName,
        Set<GroupResponseDto> groups) {
}
