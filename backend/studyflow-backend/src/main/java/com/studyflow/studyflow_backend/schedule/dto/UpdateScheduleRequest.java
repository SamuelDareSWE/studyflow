package com.studyflow.studyflow_backend.schedule.dto;

import com.studyflow.studyflow_backend.common.enums.ScheduleMode;
import com.studyflow.studyflow_backend.common.enums.ScheduleType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;

public record UpdateScheduleRequest(

        @NotBlank(message = "Schedule title is required.")
        @Size(max = 150, message = "Schedule title must not exceed 150 characters.")
        String title,

        @Size(max = 1000, message = "Schedule description must not exceed 1000 characters.")
        String description,

        @NotNull(message = "Schedule type is required.")
        ScheduleType type,

        @NotNull(message = "Schedule mode is required.")
        ScheduleMode mode,

        LocalDate scheduleDate,

        DayOfWeek dayOfWeek,

        @NotNull(message = "Schedule start time is required.")
        LocalTime startTime,

        @NotNull(message = "Schedule end time is required.")
        LocalTime endTime,

        @Size(max = 255, message = "Schedule location must not exceed 255 characters.")
        String location
) {}
