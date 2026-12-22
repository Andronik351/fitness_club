package com.example.fitness.gateway;

import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.util.Optional;

/** Временная заглушка: сеансы 1 и 2 через неделю, в сеансе 2 нет мест. */
@Component
public class StubSessionGateway implements SessionGateway {
    private int freeSpots = 10;

    public Optional<LocalDate> findDate(Long id) {
        return id == 1 || id == 2 ? Optional.of(LocalDate.now().plusDays(7)) : Optional.empty();
    }
    public synchronized boolean tryBook(Long id) {
        if (id != 1 || freeSpots == 0) return false;
        freeSpots--;
        return true;
    }
}
