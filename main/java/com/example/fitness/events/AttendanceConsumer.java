package com.example.fitness.events;

import com.example.fitness.entity.Attendance;
import com.example.fitness.repository.*;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

/** Модуль расписания считает посещаемость по событиям модуля посещений. */
@Component
public class AttendanceConsumer {
    private final AttendanceRepository attendance;
    private final VisitRepository visits;
    private final ObjectMapper json;
    public AttendanceConsumer(AttendanceRepository attendance, VisitRepository visits, ObjectMapper json) {
        this.attendance = attendance; this.visits = visits; this.json = json;
    }

    @KafkaListener(topics = FitnessEvent.TOPIC, groupId = "fitness-classes")
    public void consume(String message) {
        FitnessEvent e = json.readValue(message, FitnessEvent.class);
        if (!e.type().equals("VisitRegistered") || attendance.existsById(e.eventId())) return;
        visits.findById(e.referenceId())
                .ifPresent(v -> attendance.save(new Attendance(e.eventId(), v.getSessionId())));
    }
}
