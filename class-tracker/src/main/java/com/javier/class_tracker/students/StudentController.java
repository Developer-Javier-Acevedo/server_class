package com.javier.class_tracker.students;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import jakarta.validation.Valid;

import java.net.URI;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Student> create(@Valid @RequestBody Student student) {
        Student saved = service.create(student);
        return ResponseEntity
                .created(URI.create("/api/students/" + saved.getId()))
                .body(saved);
    }

    @GetMapping
    public List<Student> list() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Student get(@PathVariable Long id) {
        return service.findByIdOrThrow(id);
    }

    @GetMapping("/search")
    public Page<Student> search(@RequestParam(required = false) String q, Pageable pageable) {
        return service.search(q, pageable);
    }


    @PatchMapping("/{id}")
    public Student patch(@PathVariable Long id, @RequestBody Student data) {
        return service.patch(id, data);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }


    @GetMapping("/by-country")
    public Map<String, Long> byCountry() {
        return service.studentsByCountry();
    }


    @GetMapping("/{id}/preferences")
    public List<LearningPreference> preferences(@PathVariable Long id) {
        Student s = service.findByIdOrThrow(id);
        return s.getLearningPreferences();
    }
}