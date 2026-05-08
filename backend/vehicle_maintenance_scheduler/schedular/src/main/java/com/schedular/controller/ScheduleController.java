package com.schedular.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.schedular.dto.ScheduleResponse;
import com.schedular.logging.LogService;
import com.schedular.service.ScheduleService;

@RestController
public class ScheduleController {

    private final ScheduleService scheduleService;
    private final LogService logService;

    public ScheduleController(ScheduleService scheduleService,
                              LogService logService) {
        this.scheduleService = scheduleService;
        this.logService = logService;
    }

    @GetMapping("/schedule")
    public ScheduleResponse schedule() {

        logService.Log(
                "backend",
                "info",
                "controller",
                "Schedule API called"
        );

        return scheduleService.generateSchedule();
    }
}