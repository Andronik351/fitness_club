package com.example.fitness.gateway;

import com.example.fitness.entity.ClassSession;
import com.example.fitness.repository.ClassSessionRepository;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.util.Optional;

@Component
public class RepositorySessionGateway implements SessionGateway {
    private final ClassSessionRepository sessions;
    public RepositorySessionGateway(ClassSessionRepository sessions) { this.sessions = sessions; }
    public Optional<LocalDate> findDate(Long id) { return sessions.findById(id).map(ClassSession::getDate); }
    public boolean tryBook(Long id) { return sessions.findById(id).map(ClassSession::tryBook).orElse(false); }
}
