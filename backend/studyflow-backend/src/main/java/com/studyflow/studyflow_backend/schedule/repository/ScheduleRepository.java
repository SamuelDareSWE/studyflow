package com.studyflow.studyflow_backend.schedule.repository;

import com.studyflow.studyflow_backend.schedule.entity.Schedule;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.domain.Pageable;
import java.util.Optional;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {

    Optional<Schedule> findByIdAndDeletedFalse(Long id);

    Page<Schedule> findAllByDeletedFalse(Pageable pageable);

}
