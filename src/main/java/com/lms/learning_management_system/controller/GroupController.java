package com.lms.learning_management_system.controller;


import com.lms.learning_management_system.dto.GroupRequestDto;
import com.lms.learning_management_system.dto.GroupResponseDto;
import com.lms.learning_management_system.service.GroupService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Groups", description = "Управление группами.")
@RestController
@RequestMapping("/api/v1/groups")
public class GroupController {

    private final GroupService groupService;

    public GroupController(GroupService groupService) {
        this.groupService = groupService;
    }

    @Operation(summary = "Создать группу.")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GroupResponseDto createGroup(@Valid @RequestBody GroupRequestDto requestDto) {
        return groupService.createGroup(requestDto);
    }

    @Operation(summary = "Получить группу по id.")
    @GetMapping("/{id}")
    public GroupResponseDto getGroupById(@PathVariable Long id) {
        return groupService.getGroupById(id);
    }
    @Operation(summary = "Получить все группы.")
    @GetMapping
    public Page<GroupResponseDto> getAllGroups(@ParameterObject Pageable pageable) {
        return groupService.getAllGroups(pageable);
    }

    @Operation(summary = "Переписать группу.")
    @PutMapping("/{id}")
    public GroupResponseDto updateGroup(@PathVariable Long id, @Valid @RequestBody GroupRequestDto requestDto) {
        return groupService.updateGroup(id,requestDto);
    }

    @Operation(summary = "Удалить группу.")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteGroup(@PathVariable Long id) {
        groupService.deleteGroup(id);
    }
}