package com.example.fitness.events;

import java.time.Instant;
import java.util.UUID;

/** Событие предметной области; eventId нужен для идемпотентности. */
public record FitnessEvent(String eventId, String type, Long memberId, Long referenceId, Instant occurredAt) {
    public static final String TOPIC = "fitness.events";
    public static FitnessEvent of(String type, Long memberId, Long referenceId) {
        return new FitnessEvent(UUID.randomUUID().toString(), type, memberId, referenceId, Instant.now());
    }
}
