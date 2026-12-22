package com.example.fitness.repository;

import com.example.fitness.entity.Visit;
import org.springframework.data.jpa.repository.*;

public interface VisitRepository extends JpaRepository<Visit, Long> {
    long countByMemberId(Long memberId);
    boolean existsByMemberIdAndSessionId(Long memberId, Long sessionId);
}
