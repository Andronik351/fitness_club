package com.example.fitness.entity; 

import java.time.LocalDate;

public class Visit extends BaseEntity {
    private final Long memberId, sessionId;
    private final LocalDate visitDate;
    public Visit(Long memberId, Long sessionId, LocalDate visitDate) {
        this.memberId = memberId; this.sessionId = sessionId; this.visitDate = visitDate;
    }
    public Long getMemberId() { return memberId; }
    public Long getSessionId() { return sessionId; }
    public LocalDate getVisitDate() { return visitDate; }
}
