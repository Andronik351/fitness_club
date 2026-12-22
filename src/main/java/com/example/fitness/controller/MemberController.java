package com.example.fitness.controller; 

import com.example.fitness.dto.MemberDtos.*;
import com.example.fitness.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class MemberController {
    private final MemberService service;
    public MemberController(MemberService service) { this.service = service; }

    @PostMapping("/members") @ResponseStatus(HttpStatus.CREATED)
    public MemberResponse create(@Valid @RequestBody MemberRequest r) { return service.createMember(r); }
    @GetMapping("/members/{id}")
    public MemberResponse member(@PathVariable Long id) { return service.findMember(id); }
    @PostMapping("/memberships") @ResponseStatus(HttpStatus.CREATED)
    public MembershipResponse createMembership(@Valid @RequestBody MembershipRequest r) { return service.createMembership(r); }
    @GetMapping("/memberships/{id}")
    public MembershipResponse membership(@PathVariable Long id) { return service.findMembership(id); }
    @GetMapping("/members/{id}/memberships")
    public List<MembershipResponse> memberships(@PathVariable Long id) { return service.findByMember(id); }
    @PostMapping("/visits") @ResponseStatus(HttpStatus.CREATED)
    public VisitResponse visit(@Valid @RequestBody VisitRequest r) { return service.registerVisit(r); }
}
