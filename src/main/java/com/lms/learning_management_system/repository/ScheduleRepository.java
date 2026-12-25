package com.lms.learning_management_system.repository;

import com.lms.learning_management_system.entity.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {

    long deleteByEndDateBefore(LocalDate date);
}
