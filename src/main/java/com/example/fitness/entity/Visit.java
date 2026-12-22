package com.example.fitness.entity; 

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity @Table(name = "visits", uniqueConstraints = @UniqueConstraint(columnNames = {"member_id", "session_id"}))
public class Visit extends BaseEntity {
    private Long memberId, sessionId;
    private LocalDate visitDate;
    protected Visit() {}
    public Visit(Long memberId, Long sessionId, LocalDate visitDate) {
        this.memberId = memberId; this.sessionId = sessionId; this.visitDate = visitDate;
    }
    public Long getMemberId() { return memberId; }
    public Long getSessionId() { return sessionId; }
    public LocalDate getVisitDate() { return visitDate; }
}
