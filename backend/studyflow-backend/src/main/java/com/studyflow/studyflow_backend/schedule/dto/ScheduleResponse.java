package com.studyflow.studyflow_backend.schedule.dto;

import com.studyflow.studyflow_backend.common.enums.ScheduleMode;
import com.studyflow.studyflow_backend.common.enums.ScheduleType;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public record ScheduleResponse(
        Long id,
        String title,
        String description,
        ScheduleType type,
        ScheduleMode mode,
        LocalDate scheduleDate,
        DayOfWeek dayOfWeek,
        LocalTime startTime,
        LocalTime endTime,
        String location,
        Boolean active,
        Long courseId,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
