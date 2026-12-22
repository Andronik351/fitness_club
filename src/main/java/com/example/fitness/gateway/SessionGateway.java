package com.example.fitness.gateway;

import java.time.LocalDate;
import java.util.Optional;

/** Контракт с модулем расписания (студент 1). */
public interface SessionGateway {
    /** Дата сеанса или пусто, если сеанса нет. */
    Optional<LocalDate> findDate(Long sessionId);
    /** Занимает место; false, если мест нет. */
    boolean tryBook(Long sessionId);
}
