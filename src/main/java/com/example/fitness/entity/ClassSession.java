package com.example.fitness.entity; 

import java.time.*;

public class ClassSession extends BaseEntity {
    private final Long classId;
    private final LocalDate date;
    private final LocalTime time;
    private final String trainer;
    private final int capacity;
    private int booked;
    public ClassSession(Long classId, LocalDate date, LocalTime time, String trainer, int capacity) {
        this.classId = classId; this.date = date; this.time = time; this.trainer = trainer; this.capacity = capacity;
    }
    /** Занимает место, если оно есть. */
    public synchronized boolean tryBook() {
        if (booked >= capacity) return false;
        booked++;
        return true;
    }
    public Long getClassId() { return classId; }
    public LocalDate getDate() { return date; }
    public LocalTime getTime() { return time; }
    public String getTrainer() { return trainer; }
    public int getCapacity() { return capacity; }
    public synchronized int getFreeSpots() { return capacity - booked; }
}
