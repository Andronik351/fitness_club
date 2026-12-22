package com.example.fitness.gateway;

import com.example.fitness.entity.ClassSession;
import com.example.fitness.repository.ClassSessionRepository;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.util.Optional;

@Component
@org.springframework.transaction.annotation.Transactional
public class RepositorySessionGateway implements SessionGateway {
    private final ClassSessionRepository sessions;
    public RepositorySessionGateway(ClassSessionRepository sessions) { this.sessions = sessions; }
    public Optional<LocalDate> findDate(Long id) { return sessions.findDateById(id); }
    public boolean tryBook(Long id) { return sessions.findForUpdate(id).map(ClassSession::tryBook).orElse(false); }
}
