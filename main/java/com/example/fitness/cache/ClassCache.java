package com.example.fitness.cache;

import com.example.fitness.dto.ClassDtos.ClassResponse;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.*;
import tools.jackson.databind.ObjectMapper;
import java.time.Duration;
import java.util.*;

/** Cache-aside для каталога занятий: читается часто, меняется редко. */
@Component
public class ClassCache {
    private static final Duration TTL = Duration.ofMinutes(30);
    private static final String LIST = "classes:all";
    private final StringRedisTemplate redis;
    private final ObjectMapper json;
    public ClassCache(StringRedisTemplate redis, ObjectMapper json) { this.redis = redis; this.json = json; }

    public Optional<ClassResponse> get(Long id) {
        return Optional.ofNullable(redis.opsForValue().get("class:" + id))
                .map(v -> json.readValue(v, ClassResponse.class));
    }
    public void put(ClassResponse c) { redis.opsForValue().set("class:" + c.id(), json.writeValueAsString(c), TTL); }
    public Optional<List<ClassResponse>> getAll() {
        return Optional.ofNullable(redis.opsForValue().get(LIST))
                .map(v -> List.of(json.readValue(v, ClassResponse[].class)));
    }
    public void putAll(List<ClassResponse> all) { redis.opsForValue().set(LIST, json.writeValueAsString(all), TTL); }

    /** Инвалидация после коммита транзакции. */
    public void evictAfterCommit(Long id) {
        TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
            @Override public void afterCommit() { redis.delete(List.of("class:" + id, LIST)); }
        });
    }
}
