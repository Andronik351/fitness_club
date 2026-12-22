package com.example.fitness.controller; 

import com.example.fitness.dto.ClassDtos.*;
import com.example.fitness.service.ClassService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ClassController {
    private final ClassService service;
    public ClassController(ClassService service) { this.service = service; }

    @PostMapping("/classes") @ResponseStatus(HttpStatus.CREATED)
    public ClassResponse create(@Valid @RequestBody ClassRequest r) { return service.create(r); }
    @GetMapping("/classes")
    public List<ClassResponse> all() { return service.findAll(); }
    @GetMapping("/classes/{id}")
    public ClassResponse one(@PathVariable Long id) { return service.find(id); }
    @PutMapping("/classes/{id}")
    public ClassResponse update(@PathVariable Long id, @Valid @RequestBody ClassRequest r) { return service.update(id, r); }
    @DeleteMapping("/classes/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
    @PostMapping("/classes/{id}/sessions") @ResponseStatus(HttpStatus.CREATED)
    public SessionResponse addSession(@PathVariable Long id, @Valid @RequestBody SessionRequest r) {
        return service.addSession(id, r);
    }
    @GetMapping("/sessions")
    public List<SessionResponse> sessions() { return service.findSessions(); }
}
