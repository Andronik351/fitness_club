package com.example.fitness.entity; 

import java.time.LocalDate;

public class Membership extends BaseEntity {
    public enum Type {
        MONTHLY(1), QUARTERLY(3), YEARLY(12);
        private final int months;
        Type(int months) { this.months = months; }
    }
    public enum Status { PENDING, ACTIVE, EXPIRED }
    private final Long memberId;
    private final Type type;
    private final LocalDate startDate, endDate;
    public Membership(Long memberId, Type type, LocalDate startDate) {
        this.memberId = memberId; this.type = type; this.startDate = startDate;
        this.endDate = startDate.plusMonths(type.months).minusDays(1);
    }
    public Status statusAt(LocalDate day) {
        if (day.isBefore(startDate)) return Status.PENDING;
        return day.isAfter(endDate) ? Status.EXPIRED : Status.ACTIVE;
    }
    public boolean overlaps(Membership o) { return !startDate.isAfter(o.endDate) && !o.startDate.isAfter(endDate); }
    public Long getMemberId() { return memberId; }
    public Type getType() { return type; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
}
