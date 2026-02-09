package com.javier.class_tracker.progress.dto;

import java.time.LocalDateTime;

public class ClassProgressResponse {

    private Long id;
    private Long studentId;

    private LocalDateTime classAt;
    private Integer durationMinutes;

    private String topic;
    private String contentSeen;
    private String notes;

    private Short performance;
    private Boolean needsReinforcement;
    private String reinforcementNotes;

    private String homework;
    private Boolean homeworkDone;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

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
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
}
