package com.example.fitness.dto; 

import com.example.fitness.entity.FitnessClass.Level;
import com.example.fitness.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public final class ClassDtos {
    public record ClassRequest(@NotBlank String name, @Size(max = 500) String description, @NotNull Level level) {}
    public record SessionRequest(@NotNull @FutureOrPresent LocalDate date, @NotNull LocalTime time,
                                 @NotBlank String trainer, @NotNull @Positive Integer capacity) {}
    public record ClassResponse(Long id, String name, String description, Level level) {
        public static ClassResponse of(FitnessClass c) {
            return new ClassResponse(c.getId(), c.getName(), c.getDescription(), c.getLevel());
        }
    }
    public record SessionResponse(Long id, Long classId, LocalDate date, LocalTime time, String trainer,
                                  int capacity, int freeSpots) {
        public static SessionResponse of(ClassSession s) {
            return new SessionResponse(s.getId(), s.getClassId(), s.getDate(), s.getTime(), s.getTrainer(),
                    s.getCapacity(), s.getFreeSpots());
        }
    }
}
