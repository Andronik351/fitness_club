package com.example.fitness.entity; 

import jakarta.persistence.*;
import java.time.*;

@Entity @Table(name = "class_sessions")
public class ClassSession extends BaseEntity {
    private Long classId;
    private LocalDate date;
    private LocalTime time;
    private String trainer;
    private int capacity;
    private int booked;
    protected ClassSession() {}
    public ClassSession(Long classId, LocalDate date, LocalTime time, String trainer, int capacity) {
        this.classId = classId; this.date = date; this.time = time; this.trainer = trainer; this.capacity = capacity;
    }
    /** Занимает место, если оно есть. */
    public boolean tryBook() {
        if (booked >= capacity) return false;
        booked++;
        return true;
    }
    public Long getClassId() { return classId; }
    public LocalDate getDate() { return date; }
    public LocalTime getTime() { return time; }
    public String getTrainer() { return trainer; }
    public int getCapacity() { return capacity; }
    public int getFreeSpots() { return capacity - booked; }
}
