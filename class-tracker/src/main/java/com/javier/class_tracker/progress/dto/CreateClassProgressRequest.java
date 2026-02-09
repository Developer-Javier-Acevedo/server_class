package com.javier.class_tracker.progress.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public class CreateClassProgressRequest {

    
   @NotNull(message = "Class date is required")
    private LocalDateTime classAt;

    @NotNull(message = "Duration is required")
    @Min(value = 1, message = "Duration must be at least 1 minute")
    @Max(value = 600, message = "Duration cannot exceed 600 minutes")
    private Integer durationMinutes;

    @NotBlank(message = "Topic is required")
    @Size(max = 200, message = "Topic must be at most 200 characters")
    private String topic;

    @Size(max = 10000, message = "Content seen is too long")
    private String contentSeen;

    @Size(max = 10000, message = "Notes is too long")
    private String notes;

    @NotNull(message = "Performance is required")
    @Min(value = 1, message = "Performance must be between 1 and 5")
    @Max(value = 5, message = "Performance must be between 1 and 5")
    private Short performance;

    private Boolean needsReinforcement;

    @Size(max = 10000, message = "Reinforcement notes is too long")
    private String reinforcementNotes;

    @Size(max = 10000, message = "Homework is too long")
    private String homework;

    private Boolean homeworkDone; // usually null on create

    // getters & setters (igual a los tuyos)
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
}
