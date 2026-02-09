package com.javier.class_tracker.progress;

import com.javier.class_tracker.progress.dto.ClassProgressResponse;
import com.javier.class_tracker.progress.dto.CreateClassProgressRequest;
import com.javier.class_tracker.progress.dto.UpdateClassProgressRequest;
import com.javier.class_tracker.students.Student;
import com.javier.class_tracker.students.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class StudentClassProgressService {

    private final StudentClassProgressRepository repository;
    private final StudentService studentService;

    public StudentClassProgressService(
            StudentClassProgressRepository repository,
            StudentService studentService) {
        this.repository = repository;
        this.studentService = studentService;
    }

    // -------------------------
    // CREATE
    // -------------------------
    public StudentClassProgress create(Long studentId, CreateClassProgressRequest dto) {
        Student student = studentService.getById(studentId);

        StudentClassProgress entity = new StudentClassProgress();
        entity.setStudent(student);

        mapCreateDto(dto, entity);

        return repository.save(entity);
    }

    private void mapCreateDto(CreateClassProgressRequest dto, StudentClassProgress entity) {
        entity.setClassAt(dto.getClassAt());
        entity.setDurationMinutes(dto.getDurationMinutes());
        entity.setTopic(dto.getTopic());
        entity.setContentSeen(dto.getContentSeen());
        entity.setNotes(dto.getNotes());
        entity.setPerformance(dto.getPerformance());
        entity.setNeedsReinforcement(Boolean.TRUE.equals(dto.getNeedsReinforcement()));
        entity.setReinforcementNotes(dto.getReinforcementNotes());
        entity.setHomework(dto.getHomework());
        entity.setHomeworkDone(dto.getHomeworkDone());
    }
    // -------------------------
    // LIST by student (no pagination)
    // -------------------------
    public List<ClassProgressResponse> findByStudent(Long studentId) {
        studentService.getById(studentId);

        return repository.findByStudent_Id(studentId)
                .stream()
                .map(this::toResponse)
                .toList();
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
    // -------------------------
    // PATCH (partial update)
    // -------------------------
    @Transactional
    public StudentClassProgress patch(Long studentId, Long classId, UpdateClassProgressRequest dto) {

        StudentClassProgress existing = repository.findById(classId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Class progress not found"));

        if (existing.getStudent() == null || existing.getStudent().getId() == null
                || !existing.getStudent().getId().equals(studentId)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "This class does not belong to the student");
        }
        applyPatch(dto, existing);
        return existing;
    }

    private void applyPatch(UpdateClassProgressRequest dto, StudentClassProgress existing) {

        if (dto.getClassAt() != null) existing.setClassAt(dto.getClassAt());
        if (dto.getDurationMinutes() != null) existing.setDurationMinutes(dto.getDurationMinutes());
        if (dto.getTopic() != null) existing.setTopic(dto.getTopic());
        if (dto.getContentSeen() != null) existing.setContentSeen(dto.getContentSeen());
        if (dto.getNotes() != null) existing.setNotes(dto.getNotes());
        if (dto.getPerformance() != null) existing.setPerformance(dto.getPerformance());
        if (dto.getNeedsReinforcement() != null) existing.setNeedsReinforcement(dto.getNeedsReinforcement());
        if (dto.getReinforcementNotes() != null) existing.setReinforcementNotes(dto.getReinforcementNotes());
        if (dto.getHomework() != null) existing.setHomework(dto.getHomework());
        if (dto.getHomeworkDone() != null) existing.setHomeworkDone(dto.getHomeworkDone());
    }

    // -------------------------
    // DELETE
    // -------------------------
    public void delete(Long studentId, Long classId) {

        StudentClassProgress existing = repository.findById(classId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Class progress not found"));

        if (existing.getStudent() == null || existing.getStudent().getId() == null
                || !existing.getStudent().getId().equals(studentId)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "This class does not belong to the student");
        }

        repository.delete(existing);
    }
}
