package com.studyflow.studyflow_backend.schedule.service;

import com.studyflow.studyflow_backend.schedule.dto.CreateScheduleRequest;
import com.studyflow.studyflow_backend.schedule.dto.ScheduleResponse;
import com.studyflow.studyflow_backend.schedule.dto.UpdateScheduleRequest;
import org.springframework.data.domain.Page;

import org.springframework.data.domain.Pageable;

public interface ScheduleService {

    ScheduleResponse createSchedule(CreateScheduleRequest request);

    ScheduleResponse getScheduleById(Long id);

    Page<ScheduleResponse> getAllSchedules(Pageable pageable);

    ScheduleResponse updateSchedule(Long id, UpdateScheduleRequest request);

    void deleteSchedule(Long id);

}
