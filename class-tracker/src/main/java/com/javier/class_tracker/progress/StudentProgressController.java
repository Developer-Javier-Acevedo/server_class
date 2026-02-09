package com.javier.class_tracker.progress;

import org.springframework.web.bind.annotation.*;

import com.javier.class_tracker.progress.dto.ClassProgressResponse;
import com.javier.class_tracker.progress.dto.CreateClassProgressRequest;
import com.javier.class_tracker.progress.dto.UpdateClassProgressRequest;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentProgressController {

    private final StudentClassProgressService service;

    public StudentProgressController(StudentClassProgressService service) {
        this.service = service;
    }

    @PostMapping("/{studentId}/classes")
    public ResponseEntity<ClassProgressResponse> create(
            @PathVariable Long studentId,
            @Valid @RequestBody CreateClassProgressRequest dto) {

        StudentClassProgress saved = service.create(studentId, dto);

        return ResponseEntity
                .created(URI.create("/api/students/" + studentId + "/classes/" + saved.getId()))
                .body(toResponse(saved));
    }

    @GetMapping("/{studentId}/classes")
    public List<ClassProgressResponse> list(@PathVariable Long studentId) {
        return service.findByStudent(studentId);
    }

    @PatchMapping("/{studentId}/classes/{classId}")
    public ResponseEntity<ClassProgressResponse> patch(
            @PathVariable Long studentId,
            @PathVariable Long classId,
            @Valid @RequestBody UpdateClassProgressRequest dto) {

        StudentClassProgress updated = service.patch(studentId, classId, dto);

        return ResponseEntity.ok(toResponse(updated));
    }

    private ClassProgressResponse toResponse(StudentClassProgress e) {
        ClassProgressResponse r = new ClassProgressResponse();

        r.setId(e.getId());
        r.setStudentId(e.getStudent() != null ? e.getStudent().getId() : null);
        r.setClassAt(e.getClassAt());
        r.setDurationMinutes(e.getDurationMinutes());
        r.setTopic(e.getTopic());
        r.setContentSeen(e.getContentSeen());
        r.setNotes(e.getNotes());
        r.setPerformance(e.getPerformance());
        r.setNeedsReinforcement(e.getNeedsReinforcement());
        r.setReinforcementNotes(e.getReinforcementNotes());
        r.setHomework(e.getHomework());
        r.setHomeworkDone(e.getHomeworkDone());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());

        return r;
    }
}
