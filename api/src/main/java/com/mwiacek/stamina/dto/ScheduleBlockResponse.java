package com.mwiacek.stamina.dto;

import com.mwiacek.stamina.entity.ScheduleBlock;
import com.mwiacek.stamina.entity.ScheduleBlockType;

import java.time.LocalDate;
import java.time.LocalTime;

public record ScheduleBlockResponse(
    Long id,
    String title,
    ScheduleBlockType type,
    LocalDate date,
    LocalTime startTime,
    LocalTime endTime,
    boolean completed,
    int xpValue
) {
    public static ScheduleBlockResponse toDto(ScheduleBlock block) {
        return new ScheduleBlockResponse(
                block.getId(),
                block.getTitle(),
                block.getType(),
                block.getDate(),
                block.getStartTime(),
                block.getEndTime(),
                block.isCompleted(),
                block.getXpValue()
        );
    }
}
