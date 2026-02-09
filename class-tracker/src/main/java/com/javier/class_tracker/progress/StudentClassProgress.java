package com.javier.class_tracker.progress;


import com.javier.class_tracker.students.Student;
import jakarta.persistence.*;

import java.time.LocalDateTime;
@Entity
@Table(name = "student_class_progress")
public class StudentClassProgress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ---- Relación con Student ----
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    // ---- Información de la clase ----
    @Column(name = "class_at", nullable = false)
    private LocalDateTime classAt;

    @Column(name = "duration_minutes", nullable = false)
    private Integer durationMinutes = 60;

    @Column(name = "topic", nullable = false, length = 200)
    private String topic;

    @Column(name = "content_seen", columnDefinition = "text")
    private String contentSeen;

    @Column(name = "notes", columnDefinition = "text")
    private String notes;

    // ---- Evaluación ----
    @Column(name = "performance", nullable = false)
    private Short performance = 3; // 1..5

    @Column(name = "needs_reinforcement", nullable = false)
    private Boolean needsReinforcement = false;

    @Column(name = "reinforcement_notes", columnDefinition = "text")
    private String reinforcementNotes;

    // ---- Tareas ----
    @Column(name = "homework", columnDefinition = "text")
    private String homework;

    @Column(name = "homework_done")
    private Boolean homeworkDone; // null = not reviewed

    // ---- Auditoría ----
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    // ---- Constructores ----
    public StudentClassProgress() {}

    // ---- Callbacks JPA ----
    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    // ---- Getters & Setters ----
    public Long getId() { return id; }

    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }

    public LocalDateTime getClassAt() { return classAt; }
    public void setClassAt(LocalDateTime classAt) { this.classAt = classAt; }

    public Integer getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(Integer durationMinutes) { this.durationMinutes = durationMinutes; }

    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }

    public String getContentSeen() { return contentSeen; }
    public void setContentSeen(String contentSeen) { this.contentSeen = contentSeen; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public Short getPerformance() { return performance; }
    public void setPerformance(Short performance) { this.performance = performance; }

    public Boolean getNeedsReinforcement() { return needsReinforcement; }
    public void setNeedsReinforcement(Boolean needsReinforcement) { this.needsReinforcement = needsReinforcement; }

    public String getReinforcementNotes() { return reinforcementNotes; }
    public void setReinforcementNotes(String reinforcementNotes) { this.reinforcementNotes = reinforcementNotes; }

    public String getHomework() { return homework; }
    public void setHomework(String homework) { this.homework = homework; }

    public Boolean getHomeworkDone() { return homeworkDone; }
    public void setHomeworkDone(Boolean homeworkDone) { this.homeworkDone = homeworkDone; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
