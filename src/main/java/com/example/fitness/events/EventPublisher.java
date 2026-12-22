package com.example.fitness.events;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;
import tools.jackson.databind.ObjectMapper;

@Component
public class EventPublisher {
    private final KafkaTemplate<String, String> kafka;
    private final ObjectMapper json;
    public EventPublisher(KafkaTemplate<String, String> kafka, ObjectMapper json) { this.kafka = kafka; this.json = json; }

    @Bean
    NewTopic fitnessTopic() { return new NewTopic(FitnessEvent.TOPIC, 1, (short) 1); }

    /** По умолчанию вызывается после коммита: об откатившихся операциях событий нет. */
    @TransactionalEventListener
    public void publish(FitnessEvent e) {
        kafka.send(FitnessEvent.TOPIC, e.memberId().toString(), json.writeValueAsString(e));
    }
}
