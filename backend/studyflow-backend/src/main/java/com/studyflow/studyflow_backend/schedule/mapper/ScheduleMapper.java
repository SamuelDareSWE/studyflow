package com.studyflow.studyflow_backend.schedule.mapper;

import com.studyflow.studyflow_backend.schedule.dto.CreateScheduleRequest;
import com.studyflow.studyflow_backend.schedule.dto.ScheduleResponse;
import com.studyflow.studyflow_backend.schedule.entity.Schedule;
import org.springframework.stereotype.Component;

@Component
public class ScheduleMapper {

    public Schedule toEntity(CreateScheduleRequest request) {
        Schedule schedule = new Schedule();

        schedule.setTitle(request.title());
        schedule.setDescription(request.description());
        schedule.setType(request.type());
        schedule.setMode(request.mode());
        schedule.setScheduleDate(request.scheduleDate());
        schedule.setDayOfWeek(request.dayOfWeek());
        schedule.setStartTime(request.startTime());
        schedule.setEndTime(request.endTime());
        schedule.setLocation(request.location());

        return schedule;
    }

    public ScheduleResponse toResponse(Schedule schedule) {
        return new ScheduleResponse(
                schedule.getId(),
                schedule.getTitle(),
                schedule.getDescription(),
                schedule.getType(),
                schedule.getMode(),
                schedule.getScheduleDate(),
                schedule.getDayOfWeek(),
                schedule.getStartTime(),
                schedule.getEndTime(),
                schedule.getLocation(),
                schedule.getActive(),
                schedule.getCourse().getId(),
                schedule.getCreatedAt(),
                schedule.getUpdatedAt()
        );
    }
}