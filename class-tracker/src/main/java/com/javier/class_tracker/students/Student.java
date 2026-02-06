package com.javier.class_tracker.students;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false, length = 150)
    private String fullName;

    @Column(length = 150)
    private String email;

    @Column(name = "country_code", nullable = false, length = 2)
    private String countryCode;

    @Column(length = 50)
    private String timezone;

    @Column(name = "photo_url", length = 500)
    private String photoUrl;

    @Column(name = "age")
    private Integer age;

    @NotBlank(message = "Native language is required")
    @Size(max = 10)
    @Column(name = "native_language", nullable = false, length = 10)
    private String nativeLanguage;

    @NotBlank(message = "Target language is required")
    @Size(max = 10)
    @Column(name = "target_language", nullable = false, length = 10)
    private String targetLanguage;

    @NotBlank(message = "Target level is required")
    @Size(max = 5)
    @Column(name = "target_level", nullable = false, length = 5)
    private String targetLevel;

    @NotBlank(message = "Desired level is required")
    @Size(max = 5)
    @Column(name = "desired_level", nullable = false, length = 5)
    private String desiredLevel;

    @Column(name = "interests", length = 1000)
    private String interests;

    @ElementCollection
    @CollectionTable(
        name = "student_learning_preferences",
        joinColumns = @JoinColumn(name = "student_id")
    )

    @Column(name = "preference", length = 30, nullable = false)
    @Enumerated(EnumType.STRING)
    private List<LearningPreference> learningPreferences;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    public Student() {}

    // Getters/Setters (te dejo solo algunos; en tu IDE los generas)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCountryCode() { return countryCode; }
    public void setCountryCode(String countryCode) { this.countryCode = countryCode; }

    public String getTimezone() { return timezone; }
    public void setTimezone(String timezone) { this.timezone = timezone; }

    public String getPhotoUrl() { return photoUrl; }
    public void setPhotoUrl(String photoUrl) { this.photoUrl = photoUrl; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public String getNativeLanguage() { return nativeLanguage; }
    public void setNativeLanguage(String nativeLanguage) { this.nativeLanguage = nativeLanguage; }

    public String getTargetLanguage() { return targetLanguage; }
    public void setTargetLanguage(String targetLanguage) { this.targetLanguage = targetLanguage; }

    public String getTargetLevel() { return targetLevel; }
    public void setTargetLevel(String targetLevel) { this.targetLevel = targetLevel; }

    public String getDesiredLevel() { return desiredLevel; }
    public void setDesiredLevel(String desiredLevel) { this.desiredLevel = desiredLevel; }

    public String getInterests() { return interests; }
    public void setInterests(String interests) { this.interests = interests; }

    public List<LearningPreference> getLearningPreferences() { return learningPreferences; }
    public void setLearningPreferences(List<LearningPreference> learningPreferences) { this.learningPreferences = learningPreferences; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
