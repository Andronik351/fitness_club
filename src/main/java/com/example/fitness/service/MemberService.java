package com.example.fitness.service; 

import com.example.fitness.cache.MemberCache;
import com.example.fitness.dto.MemberDtos.*;
import com.example.fitness.entity.*;
import com.example.fitness.gateway.SessionGateway;
import com.example.fitness.exception.ApiException;
import com.example.fitness.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.fitness.events.FitnessEvent;
import org.springframework.context.ApplicationEventPublisher;
import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class MemberService {
    private final MemberRepository members;
    private final MembershipRepository memberships;
    private final VisitRepository visits;
    private final SessionGateway sessions;
    private final MemberCache cache;
    private final ApplicationEventPublisher publisher;
    public MemberService(MemberRepository members, MembershipRepository memberships,
                         VisitRepository visits, SessionGateway sessions,
                         MemberCache cache, ApplicationEventPublisher publisher) {
        this.members = members; this.memberships = memberships; this.visits = visits; this.sessions = sessions;
        this.cache = cache;
        this.publisher = publisher;
    }
    public MemberResponse createMember(MemberRequest r) {
        if (members.existsByEmailIgnoreCase(r.email()))
            throw ApiException.conflict("Email уже зарегистрирован");
        return MemberResponse.of(members.save(new Member(r.name(), r.email(), r.phone())));
    }
    public MembershipResponse createMembership(MembershipRequest r) {
        lockMember(r.memberId());
        Membership created = new Membership(r.memberId(), r.type(), r.startDate());
        if (of(r.memberId()).stream().anyMatch(created::overlaps))
            throw ApiException.conflict("Абонемент пересекается с уже оформленным");
        Membership saved = memberships.save(created);
        cache.evictMembershipsAfterCommit(r.memberId());
        publisher.publishEvent(FitnessEvent.of("MembershipActivated", r.memberId(), saved.getId()));
        return MembershipResponse.of(saved);
    }
    public MemberResponse findMember(Long id) {
        return cache.getMember(id).orElseGet(() -> {
            MemberResponse found = members.findById(id).map(MemberResponse::of)
                    .orElseThrow(() -> ApiException.notFound("Участник не найден: " + id));
            cache.putMember(found);
            return found;
        });
    }
    public MembershipResponse findMembership(Long id) {
        return cache.getMembership(id).orElseGet(() -> {
            MembershipResponse found = memberships.findById(id).map(MembershipResponse::of)
                    .orElseThrow(() -> ApiException.notFound("Абонемент не найден: " + id));
            cache.putMembership(found);
            return found;
        });
    }
    public List<MembershipResponse> findByMember(Long memberId) {
        return cache.getMemberships(memberId).orElseGet(() -> {
            requireMember(memberId);
            List<MembershipResponse> found = of(memberId).stream().map(MembershipResponse::of).toList();
            cache.putMemberships(memberId, found);
            return found;
        });
    }
    public long countVisits(Long memberId) { return visits.countByMemberId(memberId); }
    /** Главная бизнес-операция: запись на занятие. */
    public VisitResponse registerVisit(VisitRequest r) {
        lockMember(r.memberId());
        LocalDate date = sessions.findDate(r.sessionId())
                .orElseThrow(() -> ApiException.notFound("Сеанс не найден: " + r.sessionId()));
        if (of(r.memberId()).stream().noneMatch(m -> m.statusAt(date) == Membership.Status.ACTIVE))
            throw ApiException.conflict("Нет действующего абонемента на дату занятия");
        if (visits.existsByMemberIdAndSessionId(r.memberId(), r.sessionId()))
            throw ApiException.conflict("Участник уже записан на этот сеанс");
        Visit visit = visits.saveAndFlush(new Visit(r.memberId(), r.sessionId(), date));
        // Если мест нет, исключение откатывает транзакцию вместе с сохранённым посещением
        if (!sessions.tryBook(r.sessionId())) throw ApiException.conflict("Свободных мест нет");
        publisher.publishEvent(FitnessEvent.of("VisitRegistered", r.memberId(), visit.getId()));
        return VisitResponse.of(visit);
    }
    private List<Membership> of(Long memberId) {
        return memberships.findByMemberId(memberId);
    }
    private void lockMember(Long id) {
        if (members.findForUpdate(id).isEmpty()) throw ApiException.notFound("Участник не найден: " + id);
    }
    private void requireMember(Long id) {
        if (members.findById(id).isEmpty()) throw ApiException.notFound("Участник не найден: " + id);
    }
}
