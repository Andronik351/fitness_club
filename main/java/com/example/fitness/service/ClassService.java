package com.example.fitness.service; 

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
    public ClassService(FitnessClassRepository classes, ClassSessionRepository sessions) {
        this.classes = classes; this.sessions = sessions;
    }
    public ClassResponse create(ClassRequest r) {
        return ClassResponse.of(classes.save(new FitnessClass(r.name(), r.description(), r.level())));
    }
    public List<ClassResponse> findAll() { return classes.findAll().stream().map(ClassResponse::of).toList(); }
    public ClassResponse find(Long id) { return ClassResponse.of(get(id)); }
    public ClassResponse update(Long id, ClassRequest r) {
        FitnessClass c = get(id);
        c.update(r.name(), r.description(), r.level());
        return ClassResponse.of(classes.save(c));
    }
    public void delete(Long id) {
        get(id);
        if (sessions.existsByClassId(id))
            throw ApiException.conflict("Нельзя удалить занятие, у которого есть расписание");
        classes.deleteById(id);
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
