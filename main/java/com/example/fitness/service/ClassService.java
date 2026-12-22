package com.example.fitness.service; 

import com.example.fitness.cache.ClassCache;
import com.example.fitness.dto.ClassDtos.*;
import com.example.fitness.entity.*;
import com.example.fitness.exception.ApiException;
import com.example.fitness.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class ClassService {
    private final FitnessClassRepository classes;
    private final ClassSessionRepository sessions;
    private final ClassCache cache;
    public ClassService(FitnessClassRepository classes, ClassSessionRepository sessions, ClassCache cache) {
        this.classes = classes; this.sessions = sessions; this.cache = cache;
    }
    public ClassResponse create(ClassRequest r) {
        FitnessClass c = classes.save(new FitnessClass(r.name(), r.description(), r.level()));
        cache.evictAfterCommit(c.getId());
        return ClassResponse.of(c);
    }
    public List<ClassResponse> findAll() {
        return cache.getAll().orElseGet(() -> {
            List<ClassResponse> all = classes.findAll().stream().map(ClassResponse::of).toList();
            cache.putAll(all);
            return all;
        });
    }
    public ClassResponse find(Long id) {
        return cache.get(id).orElseGet(() -> {
            ClassResponse found = ClassResponse.of(get(id));
            cache.put(found);
            return found;
        });
    }
    public ClassResponse update(Long id, ClassRequest r) {
        FitnessClass c = get(id);
        c.update(r.name(), r.description(), r.level());
        cache.evictAfterCommit(id);
        return ClassResponse.of(classes.save(c));
    }
    public void delete(Long id) {
        get(id);
        if (sessions.existsByClassId(id))
            throw ApiException.conflict("Нельзя удалить занятие, у которого есть расписание");
        classes.deleteById(id);
        cache.evictAfterCommit(id);
    }
    public SessionResponse addSession(Long classId, SessionRequest r) {
        get(classId);
        return SessionResponse.of(sessions.save(
                new ClassSession(classId, r.date(), r.time(), r.trainer(), r.capacity())));
    }
    public List<SessionResponse> findSessions() { return sessions.findAll().stream().map(SessionResponse::of).toList(); }
    private FitnessClass get(Long id) {
        return classes.findById(id).orElseThrow(() -> ApiException.notFound("Занятие не найдено: " + id));
    }
}
