package com.lms.learning_management_system.scheduler;


import com.lms.learning_management_system.repository.ScheduleRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class ScheduleCleanupTask {

    private final ScheduleRepository scheduleRepository;


    public ScheduleCleanupTask(ScheduleRepository scheduleRepository) {
        this.scheduleRepository = scheduleRepository;
    }

    @Scheduled(cron = "0 0 3 * * *")
    public void removeEndDate(){
        LocalDate now = LocalDate.now().minusYears(1);
        long delete = scheduleRepository.deleteByEndDateBefore(now);
        System.out.println("Удалено устаревших дат: " + delete);

    }
}
