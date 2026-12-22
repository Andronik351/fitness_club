package com.example.fitness.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name = "activity")
public class ActivityEntry {
    @Id private String eventId;
    private String type;
    private Long memberId, referenceId;
    private Instant occurredAt;
    protected ActivityEntry() {}
    public ActivityEntry(String eventId, String type, Long memberId, Long referenceId, Instant occurredAt) {
        this.eventId = eventId; this.type = type; this.memberId = memberId;
        this.referenceId = referenceId; this.occurredAt = occurredAt;
    }
}
