package com.example.fitness.events;

import com.example.fitness.entity.ActivityEntry;
import com.example.fitness.repository.ActivityRepository;
import org.slf4j.*;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import reactor.core.publisher.*;
import tools.jackson.databind.ObjectMapper;

@Component
public class ActivityConsumer {
    private static final Logger log = LoggerFactory.getLogger(ActivityConsumer.class);
    private final ActivityRepository activity;
    private final ObjectMapper json;
    private final Sinks.Many<FitnessEvent> sink = Sinks.many().multicast().directBestEffort();
    public ActivityConsumer(ActivityRepository activity, ObjectMapper json) { this.activity = activity; this.json = json; }

    @KafkaListener(topics = FitnessEvent.TOPIC)
    public void consume(String message) {
        FitnessEvent e = json.readValue(message, FitnessEvent.class);
        if (activity.existsById(e.eventId())) {
            log.info("Дубликат пропущен: {}", e.eventId());
            return;
        }
        activity.save(new ActivityEntry(e.eventId(), e.type(), e.memberId(), e.referenceId(), e.occurredAt()));
        log.info("Обработано событие {} участника {}", e.type(), e.memberId());
        sink.tryEmitNext(e);
    }

    public Flux<FitnessEvent> stream() { return sink.asFlux(); }
}
