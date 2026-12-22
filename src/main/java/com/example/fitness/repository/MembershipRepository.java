package com.example.fitness.repository;

import com.example.fitness.entity.Membership;
import org.springframework.data.jpa.repository.*;
import java.util.List;

public interface MembershipRepository extends JpaRepository<Membership, Long> {
    List<Membership> findByMemberId(Long memberId);
}
