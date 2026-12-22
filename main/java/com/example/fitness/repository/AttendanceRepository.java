package com.example.fitness.repository;

import com.example.fitness.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AttendanceRepository extends JpaRepository<Attendance, String> {
    long countBySessionId(Long sessionId);
}
