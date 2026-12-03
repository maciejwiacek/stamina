package com.mwiacek.stamina.dto;

import com.mwiacek.stamina.entity.ScheduleBlockType;

import java.time.LocalDate;
import java.time.LocalTime;

public record CreateScheduleBlockRequest (
        String title,
        ScheduleBlockType type,
        LocalDate date,
        LocalTime startTime,
        LocalTime endTime
) {}
