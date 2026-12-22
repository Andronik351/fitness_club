package com.example.fitness.controller;

import com.example.fitness.events.*;
import com.example.fitness.service.MemberService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.*;
import reactor.core.scheduler.Schedulers;

@RestController
@RequestMapping("/api")
public class ActivityController {
    public record Summary(String name, int memberships, long visits) {}
    private final ActivityConsumer consumer;
    private final MemberService service;
    public ActivityController(ActivityConsumer consumer, MemberService service) {
        this.consumer = consumer; this.service = service;
    }

    /** Flux: поток событий (Server-Sent Events), поток сервера не ждёт новых данных. */
    @GetMapping(value = "/events/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<FitnessEvent> stream() { return consumer.stream(); }

    /** Mono: три блокирующих запроса выполняются параллельно на boundedElastic. */
    @GetMapping("/members/{id}/summary")
    public Mono<Summary> summary(@PathVariable Long id) {
        return Mono.zip(
                Mono.fromCallable(() -> service.findMember(id)).subscribeOn(Schedulers.boundedElastic()),
                Mono.fromCallable(() -> service.findByMember(id)).subscribeOn(Schedulers.boundedElastic()),
                Mono.fromCallable(() -> service.countVisits(id)).subscribeOn(Schedulers.boundedElastic()))
            .map(t -> new Summary(t.getT1().name(), t.getT2().size(), t.getT3()));
    }
}
