package com.example.fitness.repository;

import com.example.fitness.entity.Visit;
import org.springframework.data.jpa.repository.*;

public interface VisitRepository extends JpaRepository<Visit, Long> {
    boolean existsByMemberIdAndSessionId(Long memberId, Long sessionId);
}
