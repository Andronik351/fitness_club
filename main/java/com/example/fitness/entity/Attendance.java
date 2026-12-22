package com.example.fitness.entity;

import jakarta.persistence.*;

@Entity @Table(name = "attendance")
public class Attendance {
    @Id private String eventId;
    private Long sessionId;
    protected Attendance() {}
    public Attendance(String eventId, Long sessionId) { this.eventId = eventId; this.sessionId = sessionId; }
}
