package com.example.fitness.cache;

   


import com.example.fitness.dto.MemberDtos.*;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.*;
import tools.jackson.databind.ObjectMapper;
import java.time.*;
import java.util.*; /**s */

/** Cache-aside: чтение из Redis, при промахе сервис идёт в БД и кладёт результат сюда. */
@Component
public class MemberCache {
    private static final Duration PROFILE_TTL = Duration.ofMinutes(30);
    private static final Duration MEMBERSHIP_TTL = Duration.ofMinutes(10);
    private final StringRedisTemplate redis;
    private final ObjectMapper json;

    public MemberCache(StringRedisTemplate redis, ObjectMapper json) { this.redis = redis; this.json = json; }

    // Профиль участника: Hash (поле на атрибут)
    public Optional<MemberResponse> getMember(Long id) {
        Map<Object, Object> h = redis.opsForHash().entries("member:" + id);
        if (h.isEmpty()) return Optional.empty();
        return Optional.of(new MemberResponse(id, (String) h.get("name"), (String) h.get("email"), (String) h.get("phone")));
    }
    public void putMember(MemberResponse m) {
        String key = "member:" + m.id();
        redis.opsForHash().putAll(key, Map.of("name", m.name(), "email", m.email(), "phone", m.phone()));
        redis.expire(key, PROFILE_TTL);
    }

    // Абонементы: String с JSON
    public Optional<MembershipResponse> getMembership(Long id) {
        return Optional.ofNullable(redis.opsForValue().get("membership:" + id))
                .map(v -> json.readValue(v, MembershipResponse.class));
    }
    public void putMembership(MembershipResponse m) { put("membership:" + m.id(), m); }

    public Optional<List<MembershipResponse>> getMemberships(Long memberId) {
        return Optional.ofNullable(redis.opsForValue().get(listKey(memberId)))
                .map(v -> List.of(json.readValue(v, MembershipResponse[].class)));
    }
    public void putMemberships(Long memberId, List<MembershipResponse> list) { put(listKey(memberId), list); }

    /** Удаляет список только после коммита, чтобы параллельное чтение не закэшировало старые данные. */
    public void evictMembershipsAfterCommit(Long memberId) {
        TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
            @Override public void afterCommit() { redis.delete(listKey(memberId)); }
        });
    }

    private String listKey(Long memberId) { return "member:" + memberId + ":memberships"; }

    /** TTL не дальше полуночи: в полночь может измениться статус абонемента. */
    private void put(String key, Object value) {
        LocalDateTime now = LocalDateTime.now();
        Duration toMidnight = Duration.between(now, now.toLocalDate().plusDays(1).atStartOfDay());
        Duration ttl = toMidnight.compareTo(MEMBERSHIP_TTL) < 0 ? toMidnight : MEMBERSHIP_TTL;
        redis.opsForValue().set(key, json.writeValueAsString(value), ttl);
    }
}
