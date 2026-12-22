package com.example.fitness.dto; 

import com.example.fitness.entity.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public final class MemberDtos {
    public record MemberRequest(@NotBlank String name, @NotBlank @Email String email,
                                @NotBlank @Pattern(regexp = "\\+?[0-9]{7,15}") String phone) {}
    public record MembershipRequest(@NotNull Long memberId, @NotNull Membership.Type type,
                                    @NotNull @FutureOrPresent LocalDate startDate) {}
    public record VisitRequest(@NotNull Long memberId, @NotNull Long sessionId) {}
    public record MemberResponse(Long id, String name, String email, String phone) {
        public static MemberResponse of(Member m) {
            return new MemberResponse(m.getId(), m.getName(), m.getEmail(), m.getPhone());
        }
    }
    public record MembershipResponse(Long id, Long memberId, Membership.Type type, LocalDate startDate,
                                     LocalDate endDate, Membership.Status status) {
        public static MembershipResponse of(Membership m) {
            return new MembershipResponse(m.getId(), m.getMemberId(), m.getType(), m.getStartDate(),
                    m.getEndDate(), m.statusAt(LocalDate.now()));
        }
    }
    public record VisitResponse(Long id, Long memberId, Long sessionId, LocalDate visitDate) {
        public static VisitResponse of(Visit v) {
            return new VisitResponse(v.getId(), v.getMemberId(), v.getSessionId(), v.getVisitDate());
        }
    }
}
