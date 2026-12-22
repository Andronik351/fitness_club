package com.example.fitness.repository; 

import com.example.fitness.entity.BaseEntity;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/** Временное хранилище в памяти, в ЛР 2 заменяется на JpaRepository. */
public abstract class CrudStore<T extends BaseEntity> {
    private final Map<Long, T> data = new ConcurrentHashMap<>();
    private final AtomicLong ids = new AtomicLong();

    public T save(T e) {
        if (e.getId() == null) e.setId(ids.incrementAndGet());
        data.put(e.getId(), e);
        return e;
    }
    public Optional<T> findById(Long id) { return Optional.ofNullable(data.get(id)); }
    public List<T> findAll() { return data.values().stream().sorted(Comparator.comparing((T e) -> e.getId())).toList(); }
    public void deleteById(Long id) { data.remove(id); }
}
