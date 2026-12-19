package com.studyflow.studyflow_backend.schedule.entity;


import com.studyflow.studyflow_backend.common.enums.ScheduleMode;
import com.studyflow.studyflow_backend.common.enums.ScheduleType;
import com.studyflow.studyflow_backend.course.entity.Course;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "schedules")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Schedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Schedule title is required.")
    @Size(max = 150, message = "Schedule title must not exceed 150 characters.")
    @Column(nullable = false, length = 150)
    private String title;

    @Size(max = 1000, message = "Schedule must not exceed 1000 characters.")
    @Column(length = 1000)
    private String description;

    @NotNull(message = "Schedule type is required.")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ScheduleType type;

    @NotNull(message = "Schedule mode is required.")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ScheduleMode mode;

    @Column
    private LocalDate scheduleDate;

    @Enumerated(EnumType.STRING)
    @Column
    private DayOfWeek dayOfWeek;

    @NotNull(message = "Schedule start time is required.")
    @Column(nullable = false)
    private LocalTime startTime;

    @NotNull(message = "Schedule end time id required.")
    @Column(nullable = false)
    private LocalTime endTime;

    @Size(max = 255, message = "Schedule location must not exceed 255 characters.")
    @Column(length = 255)
    private String location;

    @Column(nullable = false)
    private Boolean active = true;

    @Column(nullable = false)
    private Boolean deleted = false;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    @PrePersist
    protected void onCreated() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

}
