package com.studyflow.studyflow_backend.schedule.controller;

import com.studyflow.studyflow_backend.schedule.dto.CreateScheduleRequest;
import com.studyflow.studyflow_backend.schedule.dto.ScheduleResponse;
import com.studyflow.studyflow_backend.schedule.dto.UpdateScheduleRequest;
import com.studyflow.studyflow_backend.schedule.service.ScheduleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Pageable;

@RestController
@RequestMapping("/api/v1/schedules")
@RequiredArgsConstructor
public class ScheduleController {

    private final ScheduleService scheduleService;

    @PostMapping
    public ResponseEntity<ScheduleResponse> createSchedule(
            @Valid @RequestBody CreateScheduleRequest request) {

        ScheduleResponse response = scheduleService.createSchedule(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @GetMapping("/{id}")
    public ResponseEntity<ScheduleResponse> getScheduleById(
            @PathVariable Long id) {

        return ResponseEntity.ok(scheduleService.getScheduleById(id));

    }

    @GetMapping
    public ResponseEntity<Page<ScheduleResponse>> getAllSchedules(
            @PageableDefault(size = 10, sort = "startTime")Pageable pageable) {

        return ResponseEntity.ok(scheduleService.getAllSchedules(pageable));

    }

    @PutMapping("/{id}")
    public ResponseEntity<ScheduleResponse> updateSchedule(
            @PathVariable Long id,
            @Valid @RequestBody UpdateScheduleRequest request) {

        return ResponseEntity.ok(scheduleService.updateSchedule(id, request));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSchedule(@PathVariable Long id) {

        scheduleService.deleteSchedule(id);

        return ResponseEntity.noContent().build();

    }

}
