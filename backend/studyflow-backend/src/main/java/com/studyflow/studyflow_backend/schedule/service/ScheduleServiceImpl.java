package com.studyflow.studyflow_backend.schedule.service;

import com.studyflow.studyflow_backend.common.enums.ScheduleMode;
import com.studyflow.studyflow_backend.common.exception.BadRequestException;
import com.studyflow.studyflow_backend.common.exception.ResourceNotFoundException;
import com.studyflow.studyflow_backend.course.entity.Course;
import com.studyflow.studyflow_backend.course.service.CourseService;
import com.studyflow.studyflow_backend.schedule.dto.CreateScheduleRequest;
import com.studyflow.studyflow_backend.schedule.dto.ScheduleResponse;
import com.studyflow.studyflow_backend.schedule.dto.UpdateScheduleRequest;
import com.studyflow.studyflow_backend.schedule.entity.Schedule;
import com.studyflow.studyflow_backend.schedule.mapper.ScheduleMapper;
import com.studyflow.studyflow_backend.schedule.repository.ScheduleRepository;

import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;

@Service
@RequiredArgsConstructor
@Transactional
public class ScheduleServiceImpl implements ScheduleService {

    private final ScheduleRepository scheduleRepository;

    private final ScheduleMapper scheduleMapper;

    private final CourseService courseService;

    @Override
    public ScheduleResponse createSchedule(CreateScheduleRequest request) {

        validateSchedule(
                request.mode(),
                request.scheduleDate(),
                request.dayOfWeek(),
                request.startTime(),
                request.endTime()
        );

        Course course = courseService.findCourseEntityById(request.courseId());

        Schedule schedule = scheduleMapper.toEntity(request);

        schedule.setCourse(course);
        schedule.setActive(true);
        schedule.setDeleted(false);

        Schedule savedSchedule = scheduleRepository.save(schedule);

        return scheduleMapper.toResponse(savedSchedule);
    }

    @Override
    @Transactional(readOnly = true)
    public ScheduleResponse getScheduleById(Long id) {

        Schedule schedule = findActiveScheduleById(id);

        return scheduleMapper.toResponse(schedule);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ScheduleResponse> getAllSchedules(Pageable pageable) {

        return scheduleRepository.findAllByDeletedFalse(pageable)
                .map(scheduleMapper::toResponse);

    }

    @Override
    public ScheduleResponse updateSchedule(
            Long id,
            UpdateScheduleRequest request) {

        validateSchedule(
                request.mode(),
                request.scheduleDate(),
                request.dayOfWeek(),
                request.startTime(),
                request.endTime()
        );

        Schedule schedule = findActiveScheduleById(id);

        schedule.setTitle(request.title());
        schedule.setDescription(request.description());
        schedule.setType(request.type());
        schedule.setMode(request.mode());
        schedule.setScheduleDate(request.scheduleDate());
        schedule.setDayOfWeek(request.dayOfWeek());
        schedule.setStartTime(request.startTime());
        schedule.setLocation(request.location());
        schedule.setEndTime(request.endTime());


        return scheduleMapper.toResponse(schedule);
    }

    @Override
    public void deleteSchedule(Long id) {

        Schedule schedule = findActiveScheduleById(id);

        schedule.setDeleted(true);

        scheduleRepository.save(schedule);

    }

    private Schedule findActiveScheduleById(Long id) {
        return scheduleRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Schedule not found with ID: " + id));
    }

    private void validateSchedule(
            ScheduleMode mode,
            LocalDate scheduleDate,
            DayOfWeek dayOfWeek,
            LocalTime startTime,
            LocalTime endTime
    ) {

        if (startTime == null || endTime == null) {
            throw new BadRequestException(
                    "Schedule start time and end time are required."
            );
        }

        if (!endTime.isAfter(startTime)) {
            throw new BadRequestException(
                    "Schedule end time must be later than start time."
            );
        }

        if (mode == null) {
            throw new BadRequestException("Schedule mode is required.");
        }

        switch (mode) {
            case RECURRING -> {
                if (dayOfWeek == null || scheduleDate != null) {
                    throw new BadRequestException(
                            "A recurring schedule requires a day of the week and must not have a specific date."
                    );
                }
            }

            case ONE_TIME -> {
                if (scheduleDate == null || dayOfWeek != null) {
                    throw new BadRequestException(
                            "A one-time schedule requires a specific date and must not have a day of the week."
                    );
                }
            }

        }


    }

}
