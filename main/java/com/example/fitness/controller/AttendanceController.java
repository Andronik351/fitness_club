package com.example.fitness.controller;

import com.example.fitness.dto.ClassDtos.SessionResponse;
import com.example.fitness.repository.AttendanceRepository;
import com.example.fitness.service.ClassService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.*;
import reactor.core.scheduler.Schedulers;

@RestController
@RequestMapping("/api/sessions")
public class AttendanceController {
    private final AttendanceRepository attendance;
    private final ClassService service;
    public AttendanceController(AttendanceRepository attendance, ClassService service) {
        this.attendance = attendance; this.service = service;
    }

    /** Mono: блокирующий запрос вынесен на boundedElastic. */
    @GetMapping("/{id}/attendance")
    public Mono<Long> attendance(@PathVariable Long id) {
        return Mono.fromCallable(() -> attendance.countBySessionId(id)).subscribeOn(Schedulers.boundedElastic());
    }

    /** Flux: сеансы со свободными местами, по одному объекту в строке (NDJSON). */
    @GetMapping(value = "/available", produces = MediaType.APPLICATION_NDJSON_VALUE)
    public Flux<SessionResponse> available() {
        return Mono.fromCallable(service::findSessions).subscribeOn(Schedulers.boundedElastic())
                .flatMapMany(Flux::fromIterable).filter(s -> s.freeSpots() > 0);
    }
}
